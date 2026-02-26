package com.ro.water.ui.order

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ro.water.data.firebase.FirebaseLocationHelper
import com.ro.water.data.firebase.FirebaseOrderHelper
import com.ro.water.data.firebase.OrderStatusUpdate
import com.ro.water.data.firebase.VendorLocation
import com.ro.water.data.model.Order
import com.ro.water.data.repository.OrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class OrderTrackingUiState(
    val order: Order? = null,
    val realtimeUpdate: OrderStatusUpdate? = null,
    val vendorLiveLocation: VendorLocation? = null,
    val isLoading: Boolean = true,
    val isCancelling: Boolean = false,
    val error: String? = null,
    val cancelled: Boolean = false
)

@HiltViewModel
class OrderTrackingViewModel @Inject constructor(
    private val orderRepository: OrderRepository,
    private val firebaseOrderHelper: FirebaseOrderHelper,
    private val firebaseLocationHelper: FirebaseLocationHelper,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(OrderTrackingUiState())
    val uiState: StateFlow<OrderTrackingUiState> = _uiState.asStateFlow()

    private val orderId: Long = savedStateHandle.get<Long>("orderId") ?: 0L
    private var vendorLocationJob: Job? = null

    init {
        loadOrder()
        observeRealtimeUpdates()
    }

    fun loadOrder() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            val result = orderRepository.getOrder(orderId)
            result.fold(
                onSuccess = { order ->
                    _uiState.value = _uiState.value.copy(
                        order = order,
                        isLoading = false
                    )
                    // Start observing vendor's live location if we have vendorFirebaseUid
                    order.vendorFirebaseUid?.let { uid ->
                        if (uid.isNotBlank()) startObservingVendorLocation(uid)
                    }
                },
                onFailure = { e ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = e.message ?: "فشل تحميل الطلب"
                    )
                }
            )
        }
    }

    private fun observeRealtimeUpdates() {
        viewModelScope.launch {
            firebaseOrderHelper.observeOrderStatus(orderId).collect { update ->
                if (update != null) {
                    _uiState.value = _uiState.value.copy(realtimeUpdate = update)

                    // Start observing vendor's live location when we get vendorFirebaseUid
                    if (update.vendorFirebaseUid.isNotBlank() && vendorLocationJob == null) {
                        startObservingVendorLocation(update.vendorFirebaseUid)
                    }

                    // Refresh order from backend to get latest full data
                    refreshOrder()
                }
            }
        }
    }

    private fun startObservingVendorLocation(vendorFirebaseUid: String) {
        vendorLocationJob?.cancel()
        vendorLocationJob = viewModelScope.launch {
            firebaseLocationHelper.observeVendorLocation(vendorFirebaseUid).collect { location ->
                if (location != null && location.latitude != 0.0 && location.longitude != 0.0) {
                    _uiState.value = _uiState.value.copy(vendorLiveLocation = location)
                }
            }
        }
    }

    private fun refreshOrder() {
        viewModelScope.launch {
            val result = orderRepository.getOrder(orderId)
            result.onSuccess { order ->
                _uiState.value = _uiState.value.copy(order = order)
            }
        }
    }

    fun cancelOrder() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isCancelling = true, error = null)
            val result = orderRepository.cancelOrder(orderId)
            result.fold(
                onSuccess = { order ->
                    _uiState.value = _uiState.value.copy(
                        order = order,
                        isCancelling = false,
                        cancelled = true
                    )
                },
                onFailure = { e ->
                    _uiState.value = _uiState.value.copy(
                        isCancelling = false,
                        error = e.message ?: "فشل إلغاء الطلب"
                    )
                }
            )
        }
    }
}
