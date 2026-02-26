package com.ro.water.data.api;

import com.ro.water.data.model.*;
import retrofit2.Response;
import retrofit2.http.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ$\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ$\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u00032\b\b\u0001\u0010\f\u001a\u00020\rH\u00a7@\u00a2\u0006\u0002\u0010\u000eJ$\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u0012J$\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u0010\u001a\u00020\u0014H\u00a7@\u00a2\u0006\u0002\u0010\u0015J \u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00170\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0018JH\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00170\u00040\u00032\b\b\u0001\u0010\u001b\u001a\u00020\u001c2\b\b\u0001\u0010\u001d\u001a\u00020\u001c2\b\b\u0003\u0010\u001e\u001a\u00020\u001c2\b\b\u0001\u0010\u001f\u001a\u00020\rH\u00a7@\u00a2\u0006\u0002\u0010 J,\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00170\u00040\u00032\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\rH\u00a7@\u00a2\u0006\u0002\u0010\u000eJ$\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ \u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00170\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0018J\u001a\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0018J \u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00170\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0018J$\u0010\'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00040\u00032\b\b\u0001\u0010(\u001a\u00020\rH\u00a7@\u00a2\u0006\u0002\u0010\u000eJ$\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00040\u00032\b\b\u0001\u0010\u0010\u001a\u00020*H\u00a7@\u00a2\u0006\u0002\u0010+J$\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00040\u00032\b\b\u0001\u0010\u0010\u001a\u00020-H\u00a7@\u00a2\u0006\u0002\u0010.J\u001a\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0018J$\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u00040\u00032\b\b\u0001\u00102\u001a\u00020\rH\u00a7@\u00a2\u0006\u0002\u0010\u000eJ.\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u00104\u001a\u00020\rH\u00a7@\u00a2\u0006\u0002\u00105J2\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00040\u00032\n\b\u0001\u00107\u001a\u0004\u0018\u00010\r2\n\b\u0001\u00108\u001a\u0004\u0018\u00010\rH\u00a7@\u00a2\u0006\u0002\u00109J$\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u00040\u00032\b\b\u0001\u00102\u001a\u00020\rH\u00a7@\u00a2\u0006\u0002\u0010\u000eJ$\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u00040\u00032\b\b\u0001\u0010\u0010\u001a\u00020<H\u00a7@\u00a2\u0006\u0002\u0010=J$\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u00040\u00032\b\b\u0001\u0010\u0010\u001a\u00020<H\u00a7@\u00a2\u0006\u0002\u0010=J$\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\b\u00a8\u0006@"}, d2 = {"Lcom/ro/water/data/api/RoApiService;", "", "acceptOrder", "Lretrofit2/Response;", "Lcom/ro/water/data/model/ApiResponse;", "Lcom/ro/water/data/model/Order;", "orderId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelOrder", "checkPhone", "", "phone", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOrder", "request", "Lcom/ro/water/data/model/CreateOrderRequest;", "(Lcom/ro/water/data/model/CreateOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createRating", "Lcom/ro/water/data/model/RatingRequest;", "(Lcom/ro/water/data/model/RatingRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMyOrders", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNearbyVendors", "Lcom/ro/water/data/model/Vendor;", "latitude", "", "longitude", "radiusKm", "type", "(DDDLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOnlineVendors", "getOrder", "getPendingOrders", "getProfile", "Lcom/ro/water/data/model/User;", "getVendorOrders", "login", "firebaseUid", "register", "Lcom/ro/water/data/model/RegisterRequest;", "(Lcom/ro/water/data/model/RegisterRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerVendor", "Lcom/ro/water/data/model/VendorRegisterRequest;", "(Lcom/ro/water/data/model/VendorRegisterRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleOnline", "updateFcmToken", "Ljava/lang/Void;", "token", "updateOrderStatus", "status", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProfile", "name", "address", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateUserFcmToken", "updateUserLocation", "Lcom/ro/water/data/model/LocationUpdateRequest;", "(Lcom/ro/water/data/model/LocationUpdateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateVendorLocation", "vendorCancelOrder", "app_debug"})
public abstract interface RoApiService {
    
    @retrofit2.http.POST(value = "api/auth/register")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object register(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.ro.water.data.model.RegisterRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<com.ro.water.data.model.User>>> $completion);
    
    @retrofit2.http.GET(value = "api/auth/check-phone/{phone}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object checkPhone(@retrofit2.http.Path(value = "phone")
    @org.jetbrains.annotations.NotNull()
    java.lang.String phone, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<java.lang.Boolean>>> $completion);
    
    @retrofit2.http.GET(value = "api/auth/login/{firebaseUid}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object login(@retrofit2.http.Path(value = "firebaseUid")
    @org.jetbrains.annotations.NotNull()
    java.lang.String firebaseUid, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<com.ro.water.data.model.User>>> $completion);
    
    @retrofit2.http.GET(value = "api/users/me")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getProfile(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<com.ro.water.data.model.User>>> $completion);
    
    @retrofit2.http.PUT(value = "api/users/me")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateProfile(@retrofit2.http.Query(value = "name")
    @org.jetbrains.annotations.Nullable()
    java.lang.String name, @retrofit2.http.Query(value = "address")
    @org.jetbrains.annotations.Nullable()
    java.lang.String address, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<com.ro.water.data.model.User>>> $completion);
    
    @retrofit2.http.PUT(value = "api/users/me/location")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateUserLocation(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.ro.water.data.model.LocationUpdateRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<java.lang.Void>>> $completion);
    
    @retrofit2.http.POST(value = "api/vendors/register")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object registerVendor(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.ro.water.data.model.VendorRegisterRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<com.ro.water.data.model.Vendor>>> $completion);
    
    @retrofit2.http.GET(value = "api/vendors/online")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getOnlineVendors(@retrofit2.http.Query(value = "type")
    @org.jetbrains.annotations.Nullable()
    java.lang.String type, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<java.util.List<com.ro.water.data.model.Vendor>>>> $completion);
    
    @retrofit2.http.GET(value = "api/vendors/nearby")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getNearbyVendors(@retrofit2.http.Query(value = "latitude")
    double latitude, @retrofit2.http.Query(value = "longitude")
    double longitude, @retrofit2.http.Query(value = "radiusKm")
    double radiusKm, @retrofit2.http.Query(value = "type")
    @org.jetbrains.annotations.NotNull()
    java.lang.String type, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<java.util.List<com.ro.water.data.model.Vendor>>>> $completion);
    
    @retrofit2.http.PUT(value = "api/vendors/toggle-online")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object toggleOnline(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<com.ro.water.data.model.Vendor>>> $completion);
    
    @retrofit2.http.PUT(value = "api/vendors/location")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateVendorLocation(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.ro.water.data.model.LocationUpdateRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<java.lang.Void>>> $completion);
    
    @retrofit2.http.PUT(value = "api/vendors/fcm-token")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateFcmToken(@retrofit2.http.Query(value = "token")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<java.lang.Void>>> $completion);
    
    @retrofit2.http.POST(value = "api/orders")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createOrder(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.ro.water.data.model.CreateOrderRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<com.ro.water.data.model.Order>>> $completion);
    
    @retrofit2.http.PUT(value = "api/orders/{orderId}/accept")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object acceptOrder(@retrofit2.http.Path(value = "orderId")
    long orderId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<com.ro.water.data.model.Order>>> $completion);
    
    @retrofit2.http.PUT(value = "api/orders/{orderId}/status")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateOrderStatus(@retrofit2.http.Path(value = "orderId")
    long orderId, @retrofit2.http.Query(value = "status")
    @org.jetbrains.annotations.NotNull()
    java.lang.String status, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<com.ro.water.data.model.Order>>> $completion);
    
    @retrofit2.http.PUT(value = "api/orders/{orderId}/cancel")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object cancelOrder(@retrofit2.http.Path(value = "orderId")
    long orderId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<com.ro.water.data.model.Order>>> $completion);
    
    @retrofit2.http.PUT(value = "api/orders/{orderId}/vendor-cancel")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object vendorCancelOrder(@retrofit2.http.Path(value = "orderId")
    long orderId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<com.ro.water.data.model.Order>>> $completion);
    
    @retrofit2.http.GET(value = "api/orders/{orderId}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getOrder(@retrofit2.http.Path(value = "orderId")
    long orderId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<com.ro.water.data.model.Order>>> $completion);
    
    @retrofit2.http.GET(value = "api/orders/my-orders")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMyOrders(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<java.util.List<com.ro.water.data.model.Order>>>> $completion);
    
    @retrofit2.http.GET(value = "api/orders/vendor-orders")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getVendorOrders(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<java.util.List<com.ro.water.data.model.Order>>>> $completion);
    
    @retrofit2.http.GET(value = "api/orders/pending")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPendingOrders(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<java.util.List<com.ro.water.data.model.Order>>>> $completion);
    
    @retrofit2.http.PUT(value = "api/users/me/fcm-token")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateUserFcmToken(@retrofit2.http.Query(value = "token")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<java.lang.Void>>> $completion);
    
    @retrofit2.http.POST(value = "api/ratings")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createRating(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.ro.water.data.model.RatingRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.ro.water.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}