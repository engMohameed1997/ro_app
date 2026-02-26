package com.ro.water.data.model

data class Vendor(
    val id: Long,
    val userId: Long,
    val name: String?,
    val phone: String?,
    val type: String,
    val companyName: String?,
    val description: String?,
    val pricePerUnit: Double?,
    val isOnline: Boolean,
    val currentLatitude: Double?,
    val currentLongitude: Double?,
    val completedOrders: Int?,
    val averageRating: Double?,
    val totalRatings: Int?
)
