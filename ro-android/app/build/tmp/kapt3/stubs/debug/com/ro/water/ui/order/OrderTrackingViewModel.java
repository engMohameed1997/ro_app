package com.ro.water.ui.order;

import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.ro.water.data.firebase.FirebaseLocationHelper;
import com.ro.water.data.firebase.FirebaseOrderHelper;
import com.ro.water.data.firebase.OrderStatusUpdate;
import com.ro.water.data.firebase.VendorLocation;
import com.ro.water.data.model.Order;
import com.ro.water.data.repository.OrderRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/ro/water/ui/order/OrderTrackingViewModel;", "Landroidx/lifecycle/ViewModel;", "orderRepository", "Lcom/ro/water/data/repository/OrderRepository;", "firebaseOrderHelper", "Lcom/ro/water/data/firebase/FirebaseOrderHelper;", "firebaseLocationHelper", "Lcom/ro/water/data/firebase/FirebaseLocationHelper;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "(Lcom/ro/water/data/repository/OrderRepository;Lcom/ro/water/data/firebase/FirebaseOrderHelper;Lcom/ro/water/data/firebase/FirebaseLocationHelper;Landroidx/lifecycle/SavedStateHandle;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/ro/water/ui/order/OrderTrackingUiState;", "orderId", "", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "vendorLocationJob", "Lkotlinx/coroutines/Job;", "cancelOrder", "", "loadOrder", "observeRealtimeUpdates", "refreshOrder", "startObservingVendorLocation", "vendorFirebaseUid", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class OrderTrackingViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.ro.water.data.repository.OrderRepository orderRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.ro.water.data.firebase.FirebaseOrderHelper firebaseOrderHelper = null;
    @org.jetbrains.annotations.NotNull()
    private final com.ro.water.data.firebase.FirebaseLocationHelper firebaseLocationHelper = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.ro.water.ui.order.OrderTrackingUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.ro.water.ui.order.OrderTrackingUiState> uiState = null;
    private final long orderId = 0L;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job vendorLocationJob;
    
    @javax.inject.Inject()
    public OrderTrackingViewModel(@org.jetbrains.annotations.NotNull()
    com.ro.water.data.repository.OrderRepository orderRepository, @org.jetbrains.annotations.NotNull()
    com.ro.water.data.firebase.FirebaseOrderHelper firebaseOrderHelper, @org.jetbrains.annotations.NotNull()
    com.ro.water.data.firebase.FirebaseLocationHelper firebaseLocationHelper, @org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.ro.water.ui.order.OrderTrackingUiState> getUiState() {
        return null;
    }
    
    public final void loadOrder() {
    }
    
    private final void observeRealtimeUpdates() {
    }
    
    private final void startObservingVendorLocation(java.lang.String vendorFirebaseUid) {
    }
    
    private final void refreshOrder() {
    }
    
    public final void cancelOrder() {
    }
}