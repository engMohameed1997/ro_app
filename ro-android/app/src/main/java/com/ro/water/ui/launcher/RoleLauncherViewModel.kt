package com.ro.water.ui.launcher

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ro.water.data.api.RoApiService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RoleLauncherUiState(
    val isLoading: Boolean = true,
    val userRole: String? = null,
    val error: String? = null
)

@HiltViewModel
class RoleLauncherViewModel @Inject constructor(
    private val apiService: RoApiService
) : ViewModel() {

    private val _uiState = MutableStateFlow(RoleLauncherUiState())
    val uiState: StateFlow<RoleLauncherUiState> = _uiState.asStateFlow()

    init {
        checkUserRole()
    }

    private fun checkUserRole() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val response = apiService.getProfile()
                if (response.isSuccessful && response.body()?.data != null) {
                    val user = response.body()!!.data!!
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        userRole = user.role
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = "فشل تحميل معلومات المستخدم"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "خطأ في الاتصال: ${e.message}"
                )
            }
        }
    }

    fun retry() {
        checkUserRole()
    }
}
