package com.ro.water.service;

import com.ro.water.dto.request.LocationUpdateRequest;
import com.ro.water.dto.request.VendorRegisterRequest;
import com.ro.water.dto.response.VendorResponse;
import com.ro.water.exception.BadRequestException;
import com.ro.water.exception.ResourceNotFoundException;
import com.ro.water.model.User;
import com.ro.water.model.Vendor;
import com.ro.water.model.VendorType;
import com.ro.water.repository.VendorRepository;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VendorService {

    private final VendorRepository vendorRepository;
    private final UserService userService;
    private final OrderService orderService;

    public VendorService(VendorRepository vendorRepository,
                         UserService userService,
                         @Lazy OrderService orderService) {
        this.vendorRepository = vendorRepository;
        this.userService = userService;
        this.orderService = orderService;
    }

    @Transactional
    public VendorResponse registerVendor(String firebaseUid, VendorRegisterRequest request) {
        User user = userService.getUserEntityByFirebaseUid(firebaseUid);

        if (vendorRepository.findByUserId(user.getId()).isPresent()) {
            throw new BadRequestException("أنت مسجل كبائع مسبقاً");
        }

        Vendor vendor = Vendor.builder()
                .user(user)
                .type(request.getType())
                .companyName(request.getCompanyName())
                .description(request.getDescription())
                .pricePerUnit(request.getPricePerUnit())
                .build();

        vendor = vendorRepository.save(vendor);
        return VendorResponse.fromEntity(vendor);
    }

    public VendorResponse getVendorByUserId(Long userId) {
        Vendor vendor = vendorRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("البائع غير موجود"));
        return VendorResponse.fromEntity(vendor);
    }

    public Vendor getVendorEntityById(Long id) {
        return vendorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("البائع غير موجود"));
    }

    public Vendor getVendorEntityByFirebaseUid(String firebaseUid) {
        User user = userService.getUserEntityByFirebaseUid(firebaseUid);
        return vendorRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("البائع غير موجود"));
    }

    public List<VendorResponse> getOnlineVendors(VendorType type) {
        List<Vendor> vendors = type != null
                ? vendorRepository.findByTypeAndIsOnlineTrue(type)
                : vendorRepository.findByIsOnlineTrue();
        return vendors.stream().map(VendorResponse::fromEntity).toList();
    }

    public List<VendorResponse> getNearbyVendors(double lat, double lng, double radiusKm, VendorType type) {
        List<Vendor> vendors = vendorRepository.findNearbyVendors(lat, lng, radiusKm, type.name());
        return vendors.stream().map(VendorResponse::fromEntity).toList();
    }

    @Transactional
    public VendorResponse toggleOnline(String firebaseUid) {
        Vendor vendor = getVendorEntityByFirebaseUid(firebaseUid);
        vendor.setIsOnline(!vendor.getIsOnline());
        vendor = vendorRepository.save(vendor);
        return VendorResponse.fromEntity(vendor);
    }

    @Transactional
    public void updateLocation(String firebaseUid, LocationUpdateRequest request) {
        Vendor vendor = getVendorEntityByFirebaseUid(firebaseUid);
        vendor.setCurrentLatitude(request.getLatitude());
        vendor.setCurrentLongitude(request.getLongitude());
        vendorRepository.save(vendor);

        // Auto-check proximity to active orders and trigger NEARBY if close enough
        orderService.checkVendorProximity(vendor, request.getLatitude(), request.getLongitude());
    }

    @Transactional
    public void updateFcmToken(String firebaseUid, String fcmToken) {
        Vendor vendor = getVendorEntityByFirebaseUid(firebaseUid);
        vendor.setFcmToken(fcmToken);
        vendorRepository.save(vendor);
    }
}
