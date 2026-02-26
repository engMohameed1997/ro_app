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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u00a2\u0006\u0002\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001d\u001a\u00020\tH\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\tH\u00c6\u0003JW\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\tH\u00c6\u0001J\u0013\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\t\u0010%\u001a\u00020\fH\u00d6\u0001R\u0011\u0010\r\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\n\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0010R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006&"}, d2 = {"Lcom/ro/water/ui/order/OrderTrackingUiState;", "", "order", "Lcom/ro/water/data/model/Order;", "realtimeUpdate", "Lcom/ro/water/data/firebase/OrderStatusUpdate;", "vendorLiveLocation", "Lcom/ro/water/data/firebase/VendorLocation;", "isLoading", "", "isCancelling", "error", "", "cancelled", "(Lcom/ro/water/data/model/Order;Lcom/ro/water/data/firebase/OrderStatusUpdate;Lcom/ro/water/data/firebase/VendorLocation;ZZLjava/lang/String;Z)V", "getCancelled", "()Z", "getError", "()Ljava/lang/String;", "getOrder", "()Lcom/ro/water/data/model/Order;", "getRealtimeUpdate", "()Lcom/ro/water/data/firebase/OrderStatusUpdate;", "getVendorLiveLocation", "()Lcom/ro/water/data/firebase/VendorLocation;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class OrderTrackingUiState {
    @org.jetbrains.annotations.Nullable()
    private final com.ro.water.data.model.Order order = null;
    @org.jetbrains.annotations.Nullable()
    private final com.ro.water.data.firebase.OrderStatusUpdate realtimeUpdate = null;
    @org.jetbrains.annotations.Nullable()
    private final com.ro.water.data.firebase.VendorLocation vendorLiveLocation = null;
    private final boolean isLoading = false;
    private final boolean isCancelling = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    private final boolean cancelled = false;
    
    public OrderTrackingUiState(@org.jetbrains.annotations.Nullable()
    com.ro.water.data.model.Order order, @org.jetbrains.annotations.Nullable()
    com.ro.water.data.firebase.OrderStatusUpdate realtimeUpdate, @org.jetbrains.annotations.Nullable()
    com.ro.water.data.firebase.VendorLocation vendorLiveLocation, boolean isLoading, boolean isCancelling, @org.jetbrains.annotations.Nullable()
    java.lang.String error, boolean cancelled) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.ro.water.data.model.Order getOrder() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.ro.water.data.firebase.OrderStatusUpdate getRealtimeUpdate() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.ro.water.data.firebase.VendorLocation getVendorLiveLocation() {
        return null;
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    public final boolean isCancelling() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    public final boolean getCancelled() {
        return false;
    }
    
    public OrderTrackingUiState() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.ro.water.data.model.Order component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.ro.water.data.firebase.OrderStatusUpdate component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.ro.water.data.firebase.VendorLocation component3() {
        return null;
    }
    
    public final boolean component4() {
        return false;
    }
    
    public final boolean component5() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component6() {
        return null;
    }
    
    public final boolean component7() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.ro.water.ui.order.OrderTrackingUiState copy(@org.jetbrains.annotations.Nullable()
    com.ro.water.data.model.Order order, @org.jetbrains.annotations.Nullable()
    com.ro.water.data.firebase.OrderStatusUpdate realtimeUpdate, @org.jetbrains.annotations.Nullable()
    com.ro.water.data.firebase.VendorLocation vendorLiveLocation, boolean isLoading, boolean isCancelling, @org.jetbrains.annotations.Nullable()
    java.lang.String error, boolean cancelled) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}