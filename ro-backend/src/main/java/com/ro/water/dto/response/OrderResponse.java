package com.ro.water.dto.response;

import com.ro.water.model.Order;
import com.ro.water.model.OrderStatus;
import com.ro.water.model.OrderType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class OrderResponse {
    private Long id;
    private Long customerId;
    private String customerName;
    private Long vendorId;
    private String vendorName;
    private OrderStatus status;
    private OrderType orderType;
    private Double customerLatitude;
    private Double customerLongitude;
    private String customerAddress;
    private Double vendorLatitude;
    private Double vendorLongitude;
    private String vendorFirebaseUid;
    private Integer quantity;
    private Double totalPrice;
    private Integer estimatedMinutes;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime acceptedAt;
    private LocalDateTime completedAt;

    public static OrderResponse fromEntity(Order order) {
        OrderResponseBuilder builder = OrderResponse.builder()
                .id(order.getId())
                .customerId(order.getCustomer().getId())
                .customerName(order.getCustomer().getName())
                .status(order.getStatus())
                .orderType(order.getOrderType())
                .customerLatitude(order.getCustomerLatitude())
                .customerLongitude(order.getCustomerLongitude())
                .customerAddress(order.getCustomerAddress())
                .vendorLatitude(order.getVendorLatitude())
                .vendorLongitude(order.getVendorLongitude())
                .quantity(order.getQuantity())
                .totalPrice(order.getTotalPrice())
                .estimatedMinutes(order.getEstimatedMinutes())
                .notes(order.getNotes())
                .createdAt(order.getCreatedAt())
                .acceptedAt(order.getAcceptedAt())
                .completedAt(order.getCompletedAt());

        if (order.getVendor() != null) {
            builder.vendorId(order.getVendor().getId());
            builder.vendorName(order.getVendor().getUser().getName());
            builder.vendorFirebaseUid(order.getVendor().getUser().getFirebaseUid());
        }

        return builder.build();
    }
}
