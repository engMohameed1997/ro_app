package com.ro.water.data.repository

import com.ro.water.data.api.RoApiService
import com.ro.water.data.model.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VendorRepository @Inject constructor(
    private val apiService: RoApiService
) {
    suspend fun registerVendor(request: VendorRegisterRequest): Result<Vendor> {
        return try {
            val response = apiService.registerVendor(request)
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception(response.body()?.message ?: "فشل تسجيل البائع"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getOnlineVendors(type: String? = null): Result<List<Vendor>> {
        return try {
            val response = apiService.getOnlineVendors(type)
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.success(emptyList())
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getNearbyVendors(lat: Double, lng: Double, radiusKm: Double, type: String): Result<List<Vendor>> {
        return try {
            val response = apiService.getNearbyVendors(lat, lng, radiusKm, type)
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.success(emptyList())
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun toggleOnline(): Result<Vendor> {
        return try {
            val response = apiService.toggleOnline()
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception(response.body()?.message ?: "فشل تبديل الحالة"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateLocation(lat: Double, lng: Double): Result<Unit> {
        return try {
            val response = apiService.updateVendorLocation(LocationUpdateRequest(lat, lng))
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("فشل تحديث الموقع"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateFcmToken(token: String): Result<Unit> {
        return try {
            val response = apiService.updateFcmToken(token)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("فشل تحديث التوكن"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
