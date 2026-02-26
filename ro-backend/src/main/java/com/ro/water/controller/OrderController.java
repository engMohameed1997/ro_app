package com.ro.water.controller;

import com.ro.water.dto.request.CreateOrderRequest;
import com.ro.water.dto.response.ApiResponse;
import com.ro.water.dto.response.OrderResponse;
import com.ro.water.model.OrderStatus;
import com.ro.water.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponse>> createOrder(
            Authentication authentication,
            @Valid @RequestBody CreateOrderRequest request) {
        String firebaseUid = authentication.getPrincipal().toString();
        OrderResponse order = orderService.createOrder(firebaseUid, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("تم إنشاء الطلب بنجاح", order));
    }

    @PutMapping("/{orderId}/accept")
    public ResponseEntity<ApiResponse<OrderResponse>> acceptOrder(
            Authentication authentication,
            @PathVariable Long orderId) {
        String firebaseUid = authentication.getPrincipal().toString();
        OrderResponse order = orderService.acceptOrder(firebaseUid, orderId);
        return ResponseEntity.ok(ApiResponse.success("تم قبول الطلب", order));
    }

    @PutMapping("/{orderId}/status")
    public ResponseEntity<ApiResponse<OrderResponse>> updateStatus(
            Authentication authentication,
            @PathVariable Long orderId,
            @RequestParam OrderStatus status) {
        String firebaseUid = authentication.getPrincipal().toString();
        OrderResponse order = orderService.updateOrderStatus(firebaseUid, orderId, status);
        return ResponseEntity.ok(ApiResponse.success("تم تحديث حالة الطلب", order));
    }

    @PutMapping("/{orderId}/cancel")
    public ResponseEntity<ApiResponse<OrderResponse>> cancelOrder(
            Authentication authentication,
            @PathVariable Long orderId) {
        String firebaseUid = authentication.getPrincipal().toString();
        OrderResponse order = orderService.cancelOrder(firebaseUid, orderId);
        return ResponseEntity.ok(ApiResponse.success("تم إلغاء الطلب", order));
    }

    @PutMapping("/{orderId}/vendor-cancel")
    public ResponseEntity<ApiResponse<OrderResponse>> vendorCancelOrder(
            Authentication authentication,
            @PathVariable Long orderId) {
        String firebaseUid = authentication.getPrincipal().toString();
        OrderResponse order = orderService.vendorCancelOrder(firebaseUid, orderId);
        return ResponseEntity.ok(ApiResponse.success("تم إلغاء الطلب من البائع", order));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrder(@PathVariable Long orderId) {
        OrderResponse order = orderService.getOrder(orderId);
        return ResponseEntity.ok(ApiResponse.success(order));
    }

    @GetMapping("/my-orders")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getMyOrders(Authentication authentication) {
        String firebaseUid = authentication.getPrincipal().toString();
        List<OrderResponse> orders = orderService.getCustomerOrders(firebaseUid);
        return ResponseEntity.ok(ApiResponse.success(orders));
    }

    @GetMapping("/vendor-orders")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getVendorOrders(Authentication authentication) {
        String firebaseUid = authentication.getPrincipal().toString();
        List<OrderResponse> orders = orderService.getVendorOrders(firebaseUid);
        return ResponseEntity.ok(ApiResponse.success(orders));
    }

    @GetMapping("/pending")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getPendingOrders() {
        List<OrderResponse> orders = orderService.getPendingOrders();
        return ResponseEntity.ok(ApiResponse.success(orders));
    }
}
