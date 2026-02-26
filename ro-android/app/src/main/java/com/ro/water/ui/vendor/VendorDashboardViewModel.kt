package com.ro.water.ui.vendor

import android.content.Context
import android.content.Intent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.ro.water.data.model.Order
import com.ro.water.data.model.Vendor
import com.ro.water.data.repository.OrderRepository
import com.ro.water.data.repository.VendorRepository
import com.ro.water.service.LocationService
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class VendorDashboardUiState(
        val vendor: Vendor? = null,
        val pendingOrders: List<Order> = emptyList(),
        val activeOrders: List<Order> = emptyList(),
        val isOnline: Boolean = false,
        val isLoading: Boolean = true,
        val isTogglingOnline: Boolean = false,
        val acceptingOrderId: Long? = null,
        val error: String? = null,
        val message: String? = null
)

@HiltViewModel
class VendorDashboardViewModel
@Inject
constructor(
        private val vendorRepository: VendorRepository,
        private val orderRepository: OrderRepository,
        private val firebaseDatabase: FirebaseDatabase
) : ViewModel() {

    private val _uiState = MutableStateFlow(VendorDashboardUiState())
    val uiState: StateFlow<VendorDashboardUiState> = _uiState.asStateFlow()

    private var orderUpdatesListener: ValueEventListener? = null

    init {
        loadDashboard()
    }

    fun loadDashboard() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            // Load pending orders
            val pendingResult = orderRepository.getPendingOrders()
            pendingResult.onSuccess { orders ->
                _uiState.value = _uiState.value.copy(pendingOrders = orders)
            }
            // Load vendor's active orders
            val vendorResult = orderRepository.getVendorOrders()
            vendorResult.onSuccess { orders ->
                _uiState.value =
                        _uiState.value.copy(
                                activeOrders =
                                        orders.filter {
                                            it.status in listOf("ACCEPTED", "ON_THE_WAY", "ARRIVED")
                                        }
                        )
            }
            _uiState.value = _uiState.value.copy(isLoading = false)
        }
    }

    fun toggleOnline(context: Context) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isTogglingOnline = true)
            val result = vendorRepository.toggleOnline()
            result.fold(
                    onSuccess = { vendor ->
                        val nowOnline = vendor.isOnline
                        _uiState.value =
                                _uiState.value.copy(
                                        vendor = vendor,
                                        isOnline = nowOnline,
                                        isTogglingOnline = false,
                                        message =
                                                if (nowOnline) "أنت متصل الآن"
                                                else "أنت غير متصل الآن"
                                )
                        // Start/stop location service
                        val intent = Intent(context, LocationService::class.java)
                        if (nowOnline) {
                            intent.action = LocationService.ACTION_START
                            context.startForegroundService(intent)
                        } else {
                            intent.action = LocationService.ACTION_STOP
                            context.startService(intent)
                        }
                        // Refresh pending orders when going online
                        if (nowOnline) loadDashboard()
                    },
                    onFailure = { e ->
                        _uiState.value =
                                _uiState.value.copy(
                                        isTogglingOnline = false,
                                        error = e.message ?: "فشل تبديل الحالة"
                                )
                    }
            )
        }
    }

    fun acceptOrder(orderId: Long) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(acceptingOrderId = orderId, error = null)
            val result = orderRepository.acceptOrder(orderId)
            result.fold(
                    onSuccess = { order ->
                        _uiState.value =
                                _uiState.value.copy(
                                        acceptingOrderId = null,
                                        message = "تم قبول الطلب #${order.id}"
                                )
                        // Refresh dashboard
                        loadDashboard()
                    },
                    onFailure = { e ->
                        _uiState.value =
                                _uiState.value.copy(
                                        acceptingOrderId = null,
                                        error = e.message ?: "فشل قبول الطلب"
                                )
                    }
            )
        }
    }

    fun updateOrderStatus(orderId: Long, status: String) {
        viewModelScope.launch {
            val result = orderRepository.updateOrderStatus(orderId, status)
            result.fold(
                    onSuccess = {
                        _uiState.value =
                                _uiState.value.copy(
                                        message =
                                                when (status) {
                                                    "ON_THE_WAY" -> "أنت في الطريق"
                                                    "ARRIVED" -> "تم إبلاغ الزبون بوصولك"
                                                    "DELIVERED" -> "تم إكمال الطلب بنجاح"
                                                    else -> "تم تحديث الحالة"
                                                }
                                )
                        loadDashboard()
                    },
                    onFailure = { e ->
                        _uiState.value =
                                _uiState.value.copy(error = e.message ?: "فشل تحديث الحالة")
                    }
            )
        }
    }

    fun vendorCancelOrder(orderId: Long) {
        viewModelScope.launch {
            val result = orderRepository.vendorCancelOrder(orderId)
            result.fold(
                    onSuccess = {
                        _uiState.value = _uiState.value.copy(message = "تم إلغاء الطلب #$orderId")
                        loadDashboard()
                    },
                    onFailure = { e ->
                        _uiState.value = _uiState.value.copy(error = e.message ?: "فشل إلغاء الطلب")
                    }
            )
        }
    }

    fun startPolling() {
        // Listen to Firebase RTDB for real-time new orders (instant)
        val ref = firebaseDatabase.getReference("order_updates")
        orderUpdatesListener?.let { ref.removeEventListener(it) }
        orderUpdatesListener =
                object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {
                        // A new order was created or updated - refresh from backend
                        if (_uiState.value.isOnline) {
                            loadDashboard()
                        }
                    }
                    override fun onCancelled(error: DatabaseError) {}
                }
        ref.addValueEventListener(orderUpdatesListener!!)

        // Fallback: also poll every 30 seconds in case Firebase listener misses
        viewModelScope.launch {
            while (true) {
                delay(30_000)
                if (_uiState.value.isOnline) {
                    val pendingResult = orderRepository.getPendingOrders()
                    pendingResult.onSuccess { orders ->
                        _uiState.value = _uiState.value.copy(pendingOrders = orders)
                    }
                }
            }
        }
    }

    fun clearMessage() {
        _uiState.value = _uiState.value.copy(message = null)
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    override fun onCleared() {
        super.onCleared()
        orderUpdatesListener?.let {
            firebaseDatabase.getReference("order_updates").removeEventListener(it)
        }
    }
}
