package com.ro.water.ui.auth

import android.app.Activity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.ro.water.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit
import javax.inject.Inject

sealed class AuthUiState {
    object Idle : AuthUiState()
    object SendingOtp : AuthUiState()
    object OtpSent : AuthUiState()
    object VerifyingOtp : AuthUiState()
    data class LoginSuccess(val isNewUser: Boolean) : AuthUiState()
    data class Error(val message: String) : AuthUiState()
}

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    // Holds the verification ID received from Firebase after sending OTP
    private var verificationId: String? = null

    // Used for auto-retrieval (when Firebase reads the SMS automatically)
    private var resendToken: PhoneAuthProvider.ForceResendingToken? = null

    fun sendOtp(phone: String, activity: Activity) {
        _uiState.value = AuthUiState.SendingOtp

        val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

            // Called automatically when Firebase verifies the code (e.g. via SIM)
            override fun onVerificationCompleted(credential: PhoneAuthCredential) {
                signInWithCredential(credential)
            }

            // Called when Firebase fails to send the OTP
            override fun onVerificationFailed(e: FirebaseException) {
                _uiState.value = AuthUiState.Error(
                    e.message ?: "فشل إرسال رمز التحقق"
                )
            }

            // Called when Firebase sends the OTP successfully
            override fun onCodeSent(
                vId: String,
                token: PhoneAuthProvider.ForceResendingToken
            ) {
                verificationId = vId
                resendToken = token
                _uiState.value = AuthUiState.OtpSent
            }
        }

        val options = PhoneAuthOptions.newBuilder(firebaseAuth)
            .setPhoneNumber(phone)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(callbacks)
            .build()

        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    fun resendOtp(phone: String, activity: Activity) {
        val token = resendToken
        _uiState.value = AuthUiState.SendingOtp

        val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
            override fun onVerificationCompleted(credential: PhoneAuthCredential) {
                signInWithCredential(credential)
            }

            override fun onVerificationFailed(e: FirebaseException) {
                _uiState.value = AuthUiState.Error(
                    e.message ?: "فشل إعادة إرسال رمز التحقق"
                )
            }

            override fun onCodeSent(
                vId: String,
                newToken: PhoneAuthProvider.ForceResendingToken
            ) {
                verificationId = vId
                resendToken = newToken
                _uiState.value = AuthUiState.OtpSent
            }
        }

        val optionsBuilder = PhoneAuthOptions.newBuilder(firebaseAuth)
            .setPhoneNumber(phone)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(callbacks)

        if (token != null) {
            optionsBuilder.setForceResendingToken(token)
        }

        PhoneAuthProvider.verifyPhoneNumber(optionsBuilder.build())
    }

    fun verifyOtp(code: String) {
        val vId = verificationId
        if (vId == null) {
            _uiState.value = AuthUiState.Error("لم يتم إرسال رمز التحقق بعد")
            return
        }

        _uiState.value = AuthUiState.VerifyingOtp
        val credential = PhoneAuthProvider.getCredential(vId, code)
        signInWithCredential(credential)
    }

    private fun signInWithCredential(credential: PhoneAuthCredential) {
        viewModelScope.launch {
            val result = authRepository.signInWithCredential(credential)
            result.fold(
                onSuccess = { user ->
                    // user == null means new user (not registered in backend yet)
                    _uiState.value = AuthUiState.LoginSuccess(isNewUser = user == null)
                },
                onFailure = { e ->
                    _uiState.value = AuthUiState.Error(
                        e.message ?: "فشل التحقق من الرمز"
                    )
                }
            )
        }
    }

    fun resetState() {
        _uiState.value = AuthUiState.Idle
    }
}
