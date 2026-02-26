package com.ro.water.service;

import com.ro.water.dto.request.CreateOrderRequest;
import com.ro.water.dto.response.OrderResponse;
import com.ro.water.exception.BadRequestException;
import com.ro.water.exception.ResourceNotFoundException;
import com.ro.water.model.*;
import com.ro.water.repository.OrderRepository;
import com.ro.water.repository.VendorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final VendorRepository vendorRepository;
    private final UserService userService;
    private final VendorService vendorService;
    private final NotificationService notificationService;
    private final FirebaseRealtimeService firebaseRealtimeService;

    @Value("${app.order-search-radius-km}")
    private double searchRadiusKm;

    @Value("${app.vendor-nearby-threshold-meters}")
    private double nearbyThresholdMeters;

    @Transactional
    public OrderResponse createOrder(String firebaseUid, CreateOrderRequest request) {
        User customer = userService.getUserEntityByFirebaseUid(firebaseUid);

        Order order = Order.builder()
                .customer(customer)
                .status(OrderStatus.PENDING)
                .orderType(request.getOrderType())
                .customerLatitude(request.getCustomerLatitude())
                .customerLongitude(request.getCustomerLongitude())
                .customerAddress(request.getCustomerAddress())
                .quantity(request.getQuantity())
                .notes(request.getNotes())
                .build();

        if (request.getOrderType() == OrderType.COMPANY && request.getVendorId() != null) {
            Vendor vendor = vendorService.getVendorEntityById(request.getVendorId());
            order.setVendor(vendor);
            order.setTotalPrice(vendor.getPricePerUnit() * request.getQuantity());
        }

        // SAVE FIRST so order.getId() is not null
        order = orderRepository.save(order);

        // Now send notifications with valid orderId
        if (request.getOrderType() == OrderType.COMPANY && order.getVendor() != null) {
            Vendor vendor = order.getVendor();
            if (vendor.getFcmToken() != null) {
                notificationService.sendOrderNotification(
                        vendor.getFcmToken(), order.getId(),
                        customer.getName(), request.getCustomerAddress());
            }
        } else {
            // Broadcast: send to ALL nearby vendors within search radius
            List<Vendor> nearbyVendors = vendorRepository.findNearbyVendors(
                    request.getCustomerLatitude(), request.getCustomerLongitude(),
                    searchRadiusKm, VendorType.MOBILE.name());

            if (nearbyVendors.isEmpty()) {
                // No vendors available - update status and notify customer
                order.setStatus(OrderStatus.NO_VENDOR_AVAILABLE);
                order = orderRepository.save(order);

                if (customer.getFcmToken() != null) {
                    notificationService.sendNoVendorAvailableNotification(
                            customer.getFcmToken(), order.getId());
                }

                firebaseRealtimeService.pushOrderStatusUpdate(
                        order.getId(), OrderStatus.NO_VENDOR_AVAILABLE.name(),
                        null, null, null, null);

                return OrderResponse.fromEntity(order);
            }

            // Send notification to all nearby vendors (Broadcast mode)
            for (Vendor vendor : nearbyVendors) {
                if (vendor.getFcmToken() != null) {
                    notificationService.sendOrderNotification(
                            vendor.getFcmToken(), order.getId(),
                            customer.getName(), request.getCustomerAddress());
                }
            }
        }

        // Push to Firebase RTDB
        String vendorUid = (order.getVendor() != null) ? order.getVendor().getUser().getFirebaseUid() : null;
        firebaseRealtimeService.pushOrderStatusUpdate(
                order.getId(), order.getStatus().name(),
                null, null, null, vendorUid);

        return OrderResponse.fromEntity(order);
    }

    /**
     * Accept order with PESSIMISTIC LOCK to prevent race conditions.
     * First vendor to accept wins - others get an error.
     */
    @Transactional
    public OrderResponse acceptOrder(String firebaseUid, Long orderId) {
        Vendor vendor = vendorService.getVendorEntityByFirebaseUid(firebaseUid);

        // Use pessimistic lock to prevent two vendors from accepting simultaneously
        Order order = orderRepository.findByIdForUpdate(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("الطلب غير موجود"));

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new BadRequestException("هذا الطلب تم قبوله من بائع آخر أو لم يعد متاحاً");
        }

        order.setVendor(vendor);
        order.setStatus(OrderStatus.ACCEPTED);
        order.setAcceptedAt(LocalDateTime.now());
        order.setVendorLatitude(vendor.getCurrentLatitude());
        order.setVendorLongitude(vendor.getCurrentLongitude());

        int estimatedMinutes = calculateEstimatedTime(
                vendor.getCurrentLatitude(), vendor.getCurrentLongitude(),
                order.getCustomerLatitude(), order.getCustomerLongitude());
        order.setEstimatedMinutes(estimatedMinutes);

        if (vendor.getPricePerUnit() != null && order.getQuantity() != null) {
            order.setTotalPrice(vendor.getPricePerUnit() * order.getQuantity());
        }

        order = orderRepository.save(order);

        firebaseRealtimeService.pushOrderStatusUpdate(
                orderId, OrderStatus.ACCEPTED.name(),
                vendor.getCurrentLatitude(), vendor.getCurrentLongitude(),
                estimatedMinutes, vendor.getUser().getFirebaseUid());

        User customer = order.getCustomer();
        if (customer.getFcmToken() != null) {
            notificationService.sendOrderAcceptedNotification(
                    customer.getFcmToken(), orderId,
                    vendor.getUser().getName(), estimatedMinutes);
        }

        return OrderResponse.fromEntity(order);
    }

    @Transactional
    public OrderResponse updateOrderStatus(String firebaseUid, Long orderId, OrderStatus newStatus) {
        Order order = getOrderEntity(orderId);

        order.setStatus(newStatus);

        if (newStatus == OrderStatus.DELIVERED) {
            order.setCompletedAt(LocalDateTime.now());
            Vendor vendor = order.getVendor();
            vendor.setCompletedOrders(vendor.getCompletedOrders() + 1);
            vendorRepository.save(vendor);

            User customer = order.getCustomer();
            if (customer.getFcmToken() != null) {
                notificationService.sendOrderDeliveredNotification(
                        customer.getFcmToken(), orderId);
            }
        }

        if (newStatus == OrderStatus.ARRIVED) {
            User customer = order.getCustomer();
            if (customer.getFcmToken() != null) {
                notificationService.sendVendorNearbyNotification(
                        customer.getFcmToken(), orderId,
                        order.getVendor().getUser().getName());
            }
        }

        order = orderRepository.save(order);

        Vendor v = order.getVendor();
        firebaseRealtimeService.pushOrderStatusUpdate(
                orderId, newStatus.name(),
                v != null ? v.getCurrentLatitude() : null,
                v != null ? v.getCurrentLongitude() : null,
                order.getEstimatedMinutes(),
                v != null ? v.getUser().getFirebaseUid() : null);

        if (newStatus == OrderStatus.DELIVERED) {
            firebaseRealtimeService.removeOrderUpdate(orderId);
        }

        return OrderResponse.fromEntity(order);
    }

    public OrderResponse getOrder(Long orderId) {
        return OrderResponse.fromEntity(getOrderEntity(orderId));
    }

    public List<OrderResponse> getCustomerOrders(String firebaseUid) {
        User user = userService.getUserEntityByFirebaseUid(firebaseUid);
        return orderRepository.findByCustomerIdOrderByCreatedAtDesc(user.getId())
                .stream().map(OrderResponse::fromEntity).toList();
    }

    public List<OrderResponse> getVendorOrders(String firebaseUid) {
        Vendor vendor = vendorService.getVendorEntityByFirebaseUid(firebaseUid);
        return orderRepository.findByVendorIdOrderByCreatedAtDesc(vendor.getId())
                .stream().map(OrderResponse::fromEntity).toList();
    }

    public List<OrderResponse> getPendingOrders() {
        return orderRepository.findByStatusOrderByCreatedAtDesc(OrderStatus.PENDING)
                .stream().map(OrderResponse::fromEntity).toList();
    }

    /**
     * Cancel order by customer.
     */
    @Transactional
    public OrderResponse cancelOrder(String firebaseUid, Long orderId) {
        Order order = getOrderEntity(orderId);
        User user = userService.getUserEntityByFirebaseUid(firebaseUid);

        if (!order.getCustomer().getId().equals(user.getId())) {
            throw new BadRequestException("لا يمكنك إلغاء طلب شخص آخر");
        }

        if (order.getStatus() != OrderStatus.PENDING && order.getStatus() != OrderStatus.ACCEPTED) {
            throw new BadRequestException("لا يمكن إلغاء هذا الطلب في حالته الحالية");
        }

        order.setStatus(OrderStatus.CANCELLED_BY_USER);
        order = orderRepository.save(order);

        firebaseRealtimeService.pushOrderStatusUpdate(
                orderId, OrderStatus.CANCELLED_BY_USER.name(),
                null, null, null, null);
        firebaseRealtimeService.removeOrderUpdate(orderId);

        // Notify vendor if order was already accepted
        if (order.getVendor() != null && order.getVendor().getFcmToken() != null) {
            notificationService.sendNotification(
                    order.getVendor().getFcmToken(),
                    "تم إلغاء الطلب ❌",
                    "الزبون ألغى الطلب #" + orderId,
                    Map.of("type", "ORDER_CANCELLED_BY_USER", "orderId", orderId.toString()));
        }

        return OrderResponse.fromEntity(order);
    }

    /**
     * Cancel order by vendor - returns the order to PENDING for other vendors.
     */
    @Transactional
    public OrderResponse vendorCancelOrder(String firebaseUid, Long orderId) {
        Order order = getOrderEntity(orderId);
        Vendor vendor = vendorService.getVendorEntityByFirebaseUid(firebaseUid);

        if (order.getVendor() == null || !order.getVendor().getId().equals(vendor.getId())) {
            throw new BadRequestException("ليس لديك صلاحية إلغاء هذا الطلب");
        }

        if (order.getStatus() != OrderStatus.ACCEPTED && order.getStatus() != OrderStatus.ON_THE_WAY) {
            throw new BadRequestException("لا يمكن إلغاء هذا الطلب في حالته الحالية");
        }

        // Return order to PENDING so other vendors can accept it
        order.setStatus(OrderStatus.CANCELLED_BY_VENDOR);
        order.setVendor(null);
        order.setAcceptedAt(null);
        order.setVendorLatitude(null);
        order.setVendorLongitude(null);
        order.setEstimatedMinutes(null);
        order = orderRepository.save(order);

        // Notify customer
        User customer = order.getCustomer();
        if (customer.getFcmToken() != null) {
            notificationService.sendVendorCancelledNotification(
                    customer.getFcmToken(), orderId);
        }

        firebaseRealtimeService.pushOrderStatusUpdate(
                orderId, OrderStatus.CANCELLED_BY_VENDOR.name(),
                null, null, null, null);

        // Re-broadcast to nearby vendors
        if (order.getCustomerLatitude() != null && order.getCustomerLongitude() != null) {
            List<Vendor> nearbyVendors = vendorRepository.findNearbyVendors(
                    order.getCustomerLatitude(), order.getCustomerLongitude(),
                    searchRadiusKm, VendorType.MOBILE.name());

            // Set back to PENDING for re-broadcasting
            order.setStatus(OrderStatus.PENDING);
            order = orderRepository.save(order);

            firebaseRealtimeService.pushOrderStatusUpdate(
                    orderId, OrderStatus.PENDING.name(),
                    null, null, null, null);

            for (Vendor v : nearbyVendors) {
                if (v.getFcmToken() != null && !v.getId().equals(vendor.getId())) {
                    notificationService.sendOrderNotification(
                            v.getFcmToken(), order.getId(),
                            customer.getName(), order.getCustomerAddress());
                }
            }
        }

        return OrderResponse.fromEntity(order);
    }

    private Order getOrderEntity(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("الطلب غير موجود"));
    }

    private int calculateEstimatedTime(Double vendorLat, Double vendorLng,
                                        Double customerLat, Double customerLng) {
        if (vendorLat == null || vendorLng == null || customerLat == null || customerLng == null) {
            return 15;
        }
        double distance = haversineDistance(vendorLat, vendorLng, customerLat, customerLng);
        int minutes = (int) Math.ceil(distance / 0.5);
        return Math.max(minutes, 3);
    }

    /**
     * Auto-check if vendor is near any active orders and trigger ARRIVED status + notification.
     * Called from VendorService when vendor location updates.
     */
    @Transactional
    public void checkVendorProximity(Vendor vendor, double vendorLat, double vendorLng) {
        List<Order> activeOrders = orderRepository.findByVendorIdAndStatusIn(
                vendor.getId(),
                List.of(OrderStatus.ACCEPTED, OrderStatus.ON_THE_WAY));

        for (Order order : activeOrders) {
            if (order.getCustomerLatitude() == null || order.getCustomerLongitude() == null) continue;

            double distanceKm = haversineDistance(vendorLat, vendorLng,
                    order.getCustomerLatitude(), order.getCustomerLongitude());
            double distanceMeters = distanceKm * 1000;

            if (distanceMeters <= nearbyThresholdMeters && order.getStatus() != OrderStatus.ARRIVED) {
                order.setStatus(OrderStatus.ARRIVED);
                order = orderRepository.save(order);

                User customer = order.getCustomer();
                if (customer.getFcmToken() != null) {
                    notificationService.sendVendorNearbyNotification(
                            customer.getFcmToken(), order.getId(),
                            vendor.getUser().getName());
                }

                firebaseRealtimeService.pushOrderStatusUpdate(
                        order.getId(), OrderStatus.ARRIVED.name(),
                        vendorLat, vendorLng, order.getEstimatedMinutes(),
                        vendor.getUser().getFirebaseUid());

                log.info("Vendor {} is {}m from customer for order {} - auto-triggered ARRIVED",
                        vendor.getId(), (int) distanceMeters, order.getId());
            } else if (order.getStatus() == OrderStatus.ACCEPTED || order.getStatus() == OrderStatus.ON_THE_WAY) {
                // Update ETA based on current distance
                int newEta = calculateEstimatedTime(vendorLat, vendorLng,
                        order.getCustomerLatitude(), order.getCustomerLongitude());
                if (!Integer.valueOf(newEta).equals(order.getEstimatedMinutes())) {
                    order.setEstimatedMinutes(newEta);
                    order.setVendorLatitude(vendorLat);
                    order.setVendorLongitude(vendorLng);
                    orderRepository.save(order);

                    firebaseRealtimeService.pushOrderStatusUpdate(
                            order.getId(), order.getStatus().name(),
                            vendorLat, vendorLng, newEta,
                            vendor.getUser().getFirebaseUid());
                }
            }
        }
    }

    private double haversineDistance(double lat1, double lon1, double lat2, double lon2) {
        double R = 6371;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }
}
