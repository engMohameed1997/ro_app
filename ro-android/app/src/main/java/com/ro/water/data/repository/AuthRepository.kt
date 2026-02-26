package com.ro.water.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.ro.water.data.api.RoApiService
import com.ro.water.data.model.ApiResponse
import com.ro.water.data.model.RegisterRequest
import com.ro.water.data.model.User
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private val apiService: RoApiService
) {
    val currentUser get() = firebaseAuth.currentUser

    suspend fun signInWithCredential(credential: PhoneAuthCredential): Result<User?> {
        return try {
            val authResult = firebaseAuth.signInWithCredential(credential).await()
            val firebaseUser = authResult.user ?: return Result.failure(Exception("فشل تسجيل الدخول"))
            val uid = firebaseUser.uid

            // Try login first (existing user)
            val loginResponse = apiService.login(uid)
            if (loginResponse.isSuccessful && loginResponse.body()?.data != null) {
                Result.success(loginResponse.body()?.data)
            } else {
                // New user — return null to indicate registration is needed
                Result.success(null)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun register(phone: String, name: String, role: String): Result<User> {
        return try {
            val uid = currentUser?.uid ?: return Result.failure(Exception("المستخدم غير مسجل دخول"))
            val request = RegisterRequest(
                phone = phone,
                name = name,
                firebaseUid = uid,
                role = role
            )
            val response = apiService.register(request)
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception(response.body()?.message ?: "فشل التسجيل"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun signOut() {
        firebaseAuth.signOut()
    }
}
