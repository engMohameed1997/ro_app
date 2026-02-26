package com.ro.water.ui.navigation;

import androidx.compose.runtime.Composable;
import androidx.navigation.NavType;
import com.ro.water.ui.auth.AuthViewModel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/ro/water/ui/navigation/Routes;", "", "()V", "HOME", "", "MAP", "ORDER_TRACKING", "OTP", "PHONE_LOGIN", "PROFILE", "RATING", "ROLE_LAUNCHER", "ROLE_SELECTION", "VENDOR_DASHBOARD", "app_debug"})
public final class Routes {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PHONE_LOGIN = "phone_login";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String OTP = "otp/{phone}";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ROLE_SELECTION = "role_selection";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ROLE_LAUNCHER = "role_launcher";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String HOME = "home";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String MAP = "map/{orderType}";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ORDER_TRACKING = "order_tracking/{orderId}";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String RATING = "rating/{orderId}";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String VENDOR_DASHBOARD = "vendor_dashboard";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PROFILE = "profile";
    @org.jetbrains.annotations.NotNull()
    public static final com.ro.water.ui.navigation.Routes INSTANCE = null;
    
    private Routes() {
        super();
    }
}