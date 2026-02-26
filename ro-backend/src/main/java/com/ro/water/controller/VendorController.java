package com.ro.water.controller;

import com.ro.water.dto.request.LocationUpdateRequest;
import com.ro.water.dto.request.VendorRegisterRequest;
import com.ro.water.dto.response.ApiResponse;
import com.ro.water.dto.response.VendorResponse;
import com.ro.water.model.VendorType;
import com.ro.water.service.VendorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vendors")
@RequiredArgsConstructor
public class VendorController {

    private final VendorService vendorService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<VendorResponse>> registerVendor(
            Authentication authentication,
            @Valid @RequestBody VendorRegisterRequest request) {
        String firebaseUid = authentication.getPrincipal().toString();
        VendorResponse vendor = vendorService.registerVendor(firebaseUid, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("تم تسجيل البائع بنجاح", vendor));
    }

    @GetMapping("/online")
    public ResponseEntity<ApiResponse<List<VendorResponse>>> getOnlineVendors(
            @RequestParam(required = false) VendorType type) {
        List<VendorResponse> vendors = vendorService.getOnlineVendors(type);
        return ResponseEntity.ok(ApiResponse.success(vendors));
    }

    @GetMapping("/nearby")
    public ResponseEntity<ApiResponse<List<VendorResponse>>> getNearbyVendors(
            @RequestParam double latitude,
            @RequestParam double longitude,
            @RequestParam(defaultValue = "10.0") double radiusKm,
            @RequestParam VendorType type) {
        List<VendorResponse> vendors = vendorService.getNearbyVendors(latitude, longitude, radiusKm, type);
        return ResponseEntity.ok(ApiResponse.success(vendors));
    }

    @PutMapping("/toggle-online")
    public ResponseEntity<ApiResponse<VendorResponse>> toggleOnline(Authentication authentication) {
        String firebaseUid = authentication.getPrincipal().toString();
        VendorResponse vendor = vendorService.toggleOnline(firebaseUid);
        String msg = vendor.getIsOnline() ? "أنت متصل الآن" : "أنت غير متصل الآن";
        return ResponseEntity.ok(ApiResponse.success(msg, vendor));
    }

    @PutMapping("/location")
    public ResponseEntity<ApiResponse<Void>> updateLocation(
            Authentication authentication,
            @Valid @RequestBody LocationUpdateRequest request) {
        String firebaseUid = authentication.getPrincipal().toString();
        vendorService.updateLocation(firebaseUid, request);
        return ResponseEntity.ok(ApiResponse.success("تم تحديث الموقع", null));
    }

    @PutMapping("/fcm-token")
    public ResponseEntity<ApiResponse<Void>> updateFcmToken(
            Authentication authentication,
            @RequestParam String token) {
        String firebaseUid = authentication.getPrincipal().toString();
        vendorService.updateFcmToken(firebaseUid, token);
        return ResponseEntity.ok(ApiResponse.success("تم تحديث رمز الإشعارات", null));
    }
}
