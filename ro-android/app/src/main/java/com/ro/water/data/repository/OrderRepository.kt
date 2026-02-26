package com.ro.water.data.repository

import com.ro.water.data.api.RoApiService
import com.ro.water.data.model.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OrderRepository @Inject constructor(private val apiService: RoApiService) {
    suspend fun createOrder(request: CreateOrderRequest): Result<Order> {
        return try {
            val response = apiService.createOrder(request)
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception(response.body()?.message ?: "فشل إنشاء الطلب"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun acceptOrder(orderId: Long): Result<Order> {
        return try {
            val response = apiService.acceptOrder(orderId)
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception(response.body()?.message ?: "فشل قبول الطلب"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateOrderStatus(orderId: Long, status: String): Result<Order> {
        return try {
            val response = apiService.updateOrderStatus(orderId, status)
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception(response.body()?.message ?: "فشل تحديث الحالة"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun cancelOrder(orderId: Long): Result<Order> {
        return try {
            val response = apiService.cancelOrder(orderId)
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception(response.body()?.message ?: "فشل إلغاء الطلب"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun vendorCancelOrder(orderId: Long): Result<Order> {
        return try {
            val response = apiService.vendorCancelOrder(orderId)
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception(response.body()?.message ?: "فشل إلغاء الطلب"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getOrder(orderId: Long): Result<Order> {
        return try {
            val response = apiService.getOrder(orderId)
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception(response.body()?.message ?: "فشل جلب الطلب"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getMyOrders(): Result<List<Order>> {
        return try {
            val response = apiService.getMyOrders()
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.success(emptyList())
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getVendorOrders(): Result<List<Order>> {
        return try {
            val response = apiService.getVendorOrders()
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.success(emptyList())
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getPendingOrders(): Result<List<Order>> {
        return try {
            val response = apiService.getPendingOrders()
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.success(emptyList())
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createRating(request: RatingRequest): Result<Any> {
        return try {
            val response = apiService.createRating(request)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception(response.body()?.message ?: "فشل إرسال التقييم"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
