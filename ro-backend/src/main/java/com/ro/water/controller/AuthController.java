package com.ro.water.controller;

import com.ro.water.dto.request.RegisterRequest;
import com.ro.water.dto.response.ApiResponse;
import com.ro.water.dto.response.UserResponse;
import com.ro.water.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(@Valid @RequestBody RegisterRequest request) {
        UserResponse user = userService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("تم التسجيل بنجاح", user));
    }

    @GetMapping("/check-phone/{phone}")
    public ResponseEntity<ApiResponse<Boolean>> checkPhone(@PathVariable String phone) {
        boolean exists = userService.existsByPhone(phone);
        return ResponseEntity.ok(ApiResponse.success(exists));
    }

    @GetMapping("/login/{firebaseUid}")
    public ResponseEntity<ApiResponse<UserResponse>> login(@PathVariable String firebaseUid) {
        UserResponse user = userService.getByFirebaseUid(firebaseUid);
        return ResponseEntity.ok(ApiResponse.success("تم تسجيل الدخول بنجاح", user));
    }
}
