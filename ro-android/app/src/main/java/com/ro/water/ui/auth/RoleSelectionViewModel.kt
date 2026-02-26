package com.ro.water.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.ro.water.data.model.VendorRegisterRequest
import com.ro.water.data.repository.AuthRepository
import com.ro.water.data.repository.VendorRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RoleSelectionUiState(
    val isRegistering: Boolean = false,
    val registrationDone: Boolean = false,
    val selectedRole: String? = null,
    val error: String? = null
)

@HiltViewModel
class RoleSelectionViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val vendorRepository: VendorRepository,
    private val firebaseAuth: FirebaseAuth
) : ViewModel() {

    private val _uiState = MutableStateFlow(RoleSelectionUiState())
    val uiState: StateFlow<RoleSelectionUiState> = _uiState.asStateFlow()

    fun selectRole(role: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isRegistering = true, error = null, selectedRole = role)

            val phone = firebaseAuth.currentUser?.phoneNumber ?: "+964XXXXXXXXXX"
            val name = when (role) {
                "CUSTOMER" -> "زبون"
                "VENDOR" -> "بائع"
                "COMPANY" -> "شركة"
                else -> "مستخدم"
            }

            // Map role for backend
            val backendRole = when (role) {
                "VENDOR" -> "VENDOR"
                "COMPANY" -> "VENDOR"
                else -> "CUSTOMER"
            }

            // Register user in backend
            val result = authRepository.register(phone, name, backendRole)
            result.fold(
                onSuccess = { user ->
                    // If vendor/company, also register as vendor
                    if (role == "VENDOR" || role == "COMPANY") {
                        val vendorType = if (role == "COMPANY") "COMPANY" else "MOBILE"
                        val vendorResult = vendorRepository.registerVendor(
                            VendorRegisterRequest(
                                type = vendorType,
                                companyName = if (role == "COMPANY") "شركة مياه" else null,
                                pricePerUnit = 500.0
                            )
                        )
                        vendorResult.fold(
                            onSuccess = {
                                _uiState.value = _uiState.value.copy(
                                    isRegistering = false,
                                    registrationDone = true
                                )
                            },
                            onFailure = { e ->
                                // User registered but vendor registration failed - still proceed
                                _uiState.value = _uiState.value.copy(
                                    isRegistering = false,
                                    registrationDone = true,
                                    error = e.message
                                )
                            }
                        )
                    } else {
                        _uiState.value = _uiState.value.copy(
                            isRegistering = false,
                            registrationDone = true
                        )
                    }
                },
                onFailure = { e ->
                    _uiState.value = _uiState.value.copy(
                        isRegistering = false,
                        error = e.message ?: "فشل التسجيل"
                    )
                }
            )
        }
    }
}
