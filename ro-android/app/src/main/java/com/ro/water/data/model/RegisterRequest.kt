package com.ro.water.data.model

data class RegisterRequest(
    val phone: String,
    val name: String,
    val firebaseUid: String,
    val role: String
)

data class CreateOrderRequest(
    val orderType: String,
    val vendorId: Long? = null,
    val customerLatitude: Double,
    val customerLongitude: Double,
    val customerAddress: String?,
    val quantity: Int,
    val notes: String? = null
)

data class RatingRequest(
    val orderId: Long,
    val stars: Int,
    val comment: String? = null
)

data class LocationUpdateRequest(
    val latitude: Double,
    val longitude: Double
)

data class VendorRegisterRequest(
    val type: String,
    val companyName: String? = null,
    val description: String? = null,
    val pricePerUnit: Double? = null
)
