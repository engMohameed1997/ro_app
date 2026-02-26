package com.ro.water.data.model

data class Order(
    val id: Long,
    val customerId: Long,
    val customerName: String?,
    val vendorId: Long?,
    val vendorName: String?,
    val vendorFirebaseUid: String?,
    val status: String,
    val orderType: String,
    val customerLatitude: Double?,
    val customerLongitude: Double?,
    val customerAddress: String?,
    val vendorLatitude: Double?,
    val vendorLongitude: Double?,
    val quantity: Int?,
    val totalPrice: Double?,
    val estimatedMinutes: Int?,
    val notes: String?,
    val createdAt: String?,
    val acceptedAt: String?,
    val completedAt: String?
)
