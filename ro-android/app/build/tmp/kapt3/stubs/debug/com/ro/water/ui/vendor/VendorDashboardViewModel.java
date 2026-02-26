package com.ro.water.ui.vendor;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.ViewModel;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.ro.water.data.model.Order;
import com.ro.water.data.model.Vendor;
import com.ro.water.data.repository.OrderRepository;
import com.ro.water.data.repository.VendorRepository;
import com.ro.water.service.LocationService;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0013J\u0006\u0010\u0017\u001a\u00020\u0013J\u0006\u0010\u0018\u001a\u00020\u0013J\b\u0010\u0019\u001a\u00020\u0013H\u0014J\u0006\u0010\u001a\u001a\u00020\u0013J\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2 = {"Lcom/ro/water/ui/vendor/VendorDashboardViewModel;", "Landroidx/lifecycle/ViewModel;", "vendorRepository", "Lcom/ro/water/data/repository/VendorRepository;", "orderRepository", "Lcom/ro/water/data/repository/OrderRepository;", "firebaseDatabase", "Lcom/google/firebase/database/FirebaseDatabase;", "(Lcom/ro/water/data/repository/VendorRepository;Lcom/ro/water/data/repository/OrderRepository;Lcom/google/firebase/database/FirebaseDatabase;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/ro/water/ui/vendor/VendorDashboardUiState;", "orderUpdatesListener", "Lcom/google/firebase/database/ValueEventListener;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "acceptOrder", "", "orderId", "", "clearError", "clearMessage", "loadDashboard", "onCleared", "startPolling", "toggleOnline", "context", "Landroid/content/Context;", "updateOrderStatus", "status", "", "vendorCancelOrder", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class VendorDashboardViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.ro.water.data.repository.VendorRepository vendorRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.ro.water.data.repository.OrderRepository orderRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.database.FirebaseDatabase firebaseDatabase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.ro.water.ui.vendor.VendorDashboardUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.ro.water.ui.vendor.VendorDashboardUiState> uiState = null;
    @org.jetbrains.annotations.Nullable()
    private com.google.firebase.database.ValueEventListener orderUpdatesListener;
    
    @javax.inject.Inject()
    public VendorDashboardViewModel(@org.jetbrains.annotations.NotNull()
    com.ro.water.data.repository.VendorRepository vendorRepository, @org.jetbrains.annotations.NotNull()
    com.ro.water.data.repository.OrderRepository orderRepository, @org.jetbrains.annotations.NotNull()
    com.google.firebase.database.FirebaseDatabase firebaseDatabase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.ro.water.ui.vendor.VendorDashboardUiState> getUiState() {
        return null;
    }
    
    public final void loadDashboard() {
    }
    
    public final void toggleOnline(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final void acceptOrder(long orderId) {
    }
    
    public final void updateOrderStatus(long orderId, @org.jetbrains.annotations.NotNull()
    java.lang.String status) {
    }
    
    public final void vendorCancelOrder(long orderId) {
    }
    
    public final void startPolling() {
    }
    
    public final void clearMessage() {
    }
    
    public final void clearError() {
    }
    
    @java.lang.Override()
    protected void onCleared() {
    }
}