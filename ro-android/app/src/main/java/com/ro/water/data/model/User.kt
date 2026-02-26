package com.ro.water.data.model

data class User(
    val id: Long,
    val phone: String,
    val name: String?,
    val role: String,
    val latitude: Double?,
    val longitude: Double?,
    val address: String?,
    val profileImageUrl: String?,
    val averageRating: Double?,
    val totalRatings: Int?
)
