package com.ro.water.controller;

import com.ro.water.dto.request.LocationUpdateRequest;
import com.ro.water.dto.response.ApiResponse;
import com.ro.water.dto.response.UserResponse;
import com.ro.water.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> getProfile(Authentication authentication) {
        String firebaseUid = authentication.getPrincipal().toString();
        UserResponse user = userService.getByFirebaseUid(firebaseUid);
        return ResponseEntity.ok(ApiResponse.success(user));
    }

    @PutMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> updateProfile(
            Authentication authentication,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String address) {
        String firebaseUid = authentication.getPrincipal().toString();
        UserResponse user = userService.updateProfile(firebaseUid, name, address);
        return ResponseEntity.ok(ApiResponse.success("تم تحديث الملف الشخصي", user));
    }

    @PutMapping("/me/location")
    public ResponseEntity<ApiResponse<Void>> updateLocation(
            Authentication authentication,
            @Valid @RequestBody LocationUpdateRequest request) {
        String firebaseUid = authentication.getPrincipal().toString();
        userService.updateLocation(firebaseUid, request.getLatitude(), request.getLongitude());
        return ResponseEntity.ok(ApiResponse.success("تم تحديث الموقع", null));
    }

    @PutMapping("/me/fcm-token")
    public ResponseEntity<ApiResponse<Void>> updateFcmToken(
            Authentication authentication,
            @RequestParam String token) {
        String firebaseUid = authentication.getPrincipal().toString();
        userService.updateFcmToken(firebaseUid, token);
        return ResponseEntity.ok(ApiResponse.success("تم تحديث رمز الإشعارات", null));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUser(@PathVariable Long id) {
        UserResponse user = userService.getById(id);
        return ResponseEntity.ok(ApiResponse.success(user));
    }
}
