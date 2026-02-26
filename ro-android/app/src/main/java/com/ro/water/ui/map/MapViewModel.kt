package com.ro.water.ui.map

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ro.water.data.model.CreateOrderRequest
import com.ro.water.data.model.Order
import com.ro.water.data.model.Vendor
import com.ro.water.data.repository.OrderRepository
import com.ro.water.data.repository.VendorRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MapUiState(
        val vendors: List<Vendor> = emptyList(),
        val isLoadingVendors: Boolean = false,
        val isCreatingOrder: Boolean = false,
        val createdOrder: Order? = null,
        val error: String? = null
)

@HiltViewModel
class MapViewModel
@Inject
constructor(
        private val vendorRepository: VendorRepository,
        private val orderRepository: OrderRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MapUiState())
    val uiState: StateFlow<MapUiState> = _uiState.asStateFlow()

    fun loadNearbyVendors(latitude: Double, longitude: Double, type: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoadingVendors = true, error = null)
            val vendorType = if (type == "MOBILE_VENDOR") "MOBILE" else "COMPANY"
            val result = vendorRepository.getNearbyVendors(latitude, longitude, 2.0, vendorType)
            result.fold(
                    onSuccess = { vendors ->
                        _uiState.value =
                                _uiState.value.copy(vendors = vendors, isLoadingVendors = false)
                    },
                    onFailure = { e ->
                        // Fallback: try online vendors if nearby fails
                        loadOnlineVendors(vendorType)
                    }
            )
        }
    }

    private fun loadOnlineVendors(type: String) {
        viewModelScope.launch {
            val result = vendorRepository.getOnlineVendors(type)
            result.fold(
                    onSuccess = { vendors ->
                        _uiState.value =
                                _uiState.value.copy(vendors = vendors, isLoadingVendors = false)
                    },
                    onFailure = { e ->
                        _uiState.value =
                                _uiState.value.copy(isLoadingVendors = false, error = e.message)
                    }
            )
        }
    }

    fun createOrder(
            orderType: String,
            vendorId: Long? = null,
            customerLatitude: Double,
            customerLongitude: Double,
            customerAddress: String?,
            quantity: Int,
            notes: String?
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isCreatingOrder = true, error = null)
            val request =
                    CreateOrderRequest(
                            orderType = orderType,
                            vendorId = vendorId,
                            customerLatitude = customerLatitude,
                            customerLongitude = customerLongitude,
                            customerAddress = customerAddress,
                            quantity = quantity,
                            notes = notes
                    )
            val result = orderRepository.createOrder(request)
            result.fold(
                    onSuccess = { order ->
                        _uiState.value =
                                _uiState.value.copy(isCreatingOrder = false, createdOrder = order)
                    },
                    onFailure = { e ->
                        _uiState.value =
                                _uiState.value.copy(
                                        isCreatingOrder = false,
                                        error = e.message ?: "فشل إنشاء الطلب"
                                )
                    }
            )
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    fun clearCreatedOrder() {
        _uiState.value = _uiState.value.copy(createdOrder = null)
    }
}
