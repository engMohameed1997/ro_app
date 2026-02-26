package com.ro.water.data.api

import com.ro.water.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface RoApiService {

    // Auth
    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<ApiResponse<User>>

    @GET("api/auth/check-phone/{phone}")
    suspend fun checkPhone(@Path("phone") phone: String): Response<ApiResponse<Boolean>>

    @GET("api/auth/login/{firebaseUid}")
    suspend fun login(@Path("firebaseUid") firebaseUid: String): Response<ApiResponse<User>>

    // User
    @GET("api/users/me") suspend fun getProfile(): Response<ApiResponse<User>>

    @PUT("api/users/me")
    suspend fun updateProfile(
            @Query("name") name: String?,
            @Query("address") address: String?
    ): Response<ApiResponse<User>>

    @PUT("api/users/me/location")
    suspend fun updateUserLocation(
            @Body request: LocationUpdateRequest
    ): Response<ApiResponse<Void>>

    // Vendors
    @POST("api/vendors/register")
    suspend fun registerVendor(@Body request: VendorRegisterRequest): Response<ApiResponse<Vendor>>

    @GET("api/vendors/online")
    suspend fun getOnlineVendors(
            @Query("type") type: String? = null
    ): Response<ApiResponse<List<Vendor>>>

    @GET("api/vendors/nearby")
    suspend fun getNearbyVendors(
            @Query("latitude") latitude: Double,
            @Query("longitude") longitude: Double,
            @Query("radiusKm") radiusKm: Double = 10.0,
            @Query("type") type: String
    ): Response<ApiResponse<List<Vendor>>>

    @PUT("api/vendors/toggle-online") suspend fun toggleOnline(): Response<ApiResponse<Vendor>>

    @PUT("api/vendors/location")
    suspend fun updateVendorLocation(
            @Body request: LocationUpdateRequest
    ): Response<ApiResponse<Void>>

    @PUT("api/vendors/fcm-token")
    suspend fun updateFcmToken(@Query("token") token: String): Response<ApiResponse<Void>>

    // Orders
    @POST("api/orders")
    suspend fun createOrder(@Body request: CreateOrderRequest): Response<ApiResponse<Order>>

    @PUT("api/orders/{orderId}/accept")
    suspend fun acceptOrder(@Path("orderId") orderId: Long): Response<ApiResponse<Order>>

    @PUT("api/orders/{orderId}/status")
    suspend fun updateOrderStatus(
            @Path("orderId") orderId: Long,
            @Query("status") status: String
    ): Response<ApiResponse<Order>>

    @PUT("api/orders/{orderId}/cancel")
    suspend fun cancelOrder(@Path("orderId") orderId: Long): Response<ApiResponse<Order>>

    @PUT("api/orders/{orderId}/vendor-cancel")
    suspend fun vendorCancelOrder(@Path("orderId") orderId: Long): Response<ApiResponse<Order>>

    @GET("api/orders/{orderId}")
    suspend fun getOrder(@Path("orderId") orderId: Long): Response<ApiResponse<Order>>

    @GET("api/orders/my-orders") suspend fun getMyOrders(): Response<ApiResponse<List<Order>>>

    @GET("api/orders/vendor-orders")
    suspend fun getVendorOrders(): Response<ApiResponse<List<Order>>>

    @GET("api/orders/pending") suspend fun getPendingOrders(): Response<ApiResponse<List<Order>>>

    @PUT("api/users/me/fcm-token")
    suspend fun updateUserFcmToken(@Query("token") token: String): Response<ApiResponse<Void>>

    // Ratings
    @POST("api/ratings")
    suspend fun createRating(@Body request: RatingRequest): Response<ApiResponse<Any>>
}
