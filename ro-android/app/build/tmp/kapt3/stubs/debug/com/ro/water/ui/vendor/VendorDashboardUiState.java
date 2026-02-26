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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0002\u0010\u0011J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\t\u0010!\u001a\u00020\tH\u00c6\u0003J\t\u0010\"\u001a\u00020\tH\u00c6\u0003J\t\u0010#\u001a\u00020\tH\u00c6\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\rH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0013J\u000b\u0010%\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J|\u0010\'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u00c6\u0001\u00a2\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010+\u001a\u00020,H\u00d6\u0001J\t\u0010-\u001a\u00020\u000fH\u00d6\u0001R\u0015\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0019R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d\u00a8\u0006."}, d2 = {"Lcom/ro/water/ui/vendor/VendorDashboardUiState;", "", "vendor", "Lcom/ro/water/data/model/Vendor;", "pendingOrders", "", "Lcom/ro/water/data/model/Order;", "activeOrders", "isOnline", "", "isLoading", "isTogglingOnline", "acceptingOrderId", "", "error", "", "message", "(Lcom/ro/water/data/model/Vendor;Ljava/util/List;Ljava/util/List;ZZZLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getAcceptingOrderId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getActiveOrders", "()Ljava/util/List;", "getError", "()Ljava/lang/String;", "()Z", "getMessage", "getPendingOrders", "getVendor", "()Lcom/ro/water/data/model/Vendor;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/ro/water/data/model/Vendor;Ljava/util/List;Ljava/util/List;ZZZLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/ro/water/ui/vendor/VendorDashboardUiState;", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class VendorDashboardUiState {
    @org.jetbrains.annotations.Nullable()
    private final com.ro.water.data.model.Vendor vendor = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.ro.water.data.model.Order> pendingOrders = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.ro.water.data.model.Order> activeOrders = null;
    private final boolean isOnline = false;
    private final boolean isLoading = false;
    private final boolean isTogglingOnline = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long acceptingOrderId = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String message = null;
    
    public VendorDashboardUiState(@org.jetbrains.annotations.Nullable()
    com.ro.water.data.model.Vendor vendor, @org.jetbrains.annotations.NotNull()
    java.util.List<com.ro.water.data.model.Order> pendingOrders, @org.jetbrains.annotations.NotNull()
    java.util.List<com.ro.water.data.model.Order> activeOrders, boolean isOnline, boolean isLoading, boolean isTogglingOnline, @org.jetbrains.annotations.Nullable()
    java.lang.Long acceptingOrderId, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.Nullable()
    java.lang.String message) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.ro.water.data.model.Vendor getVendor() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.ro.water.data.model.Order> getPendingOrders() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.ro.water.data.model.Order> getActiveOrders() {
        return null;
    }
    
    public final boolean isOnline() {
        return false;
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    public final boolean isTogglingOnline() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getAcceptingOrderId() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getMessage() {
        return null;
    }
    
    public VendorDashboardUiState() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.ro.water.data.model.Vendor component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.ro.water.data.model.Order> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.ro.water.data.model.Order> component3() {
        return null;
    }
    
    public final boolean component4() {
        return false;
    }
    
    public final boolean component5() {
        return false;
    }
    
    public final boolean component6() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component7() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.ro.water.ui.vendor.VendorDashboardUiState copy(@org.jetbrains.annotations.Nullable()
    com.ro.water.data.model.Vendor vendor, @org.jetbrains.annotations.NotNull()
    java.util.List<com.ro.water.data.model.Order> pendingOrders, @org.jetbrains.annotations.NotNull()
    java.util.List<com.ro.water.data.model.Order> activeOrders, boolean isOnline, boolean isLoading, boolean isTogglingOnline, @org.jetbrains.annotations.Nullable()
    java.lang.Long acceptingOrderId, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.Nullable()
    java.lang.String message) {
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