package com.ro.water.util;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0004\u0012\u0013\u0014\u0015B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/ro/water/util/Constants;", "", "()V", "DEFAULT_LATITUDE", "", "DEFAULT_LONGITUDE", "DEFAULT_ZOOM", "IRAQ_PHONE_LENGTH", "", "IRAQ_PHONE_PREFIX", "", "ORDER_SEARCH_RADIUS_KM", "OTP_LENGTH", "OTP_TIMEOUT_SECONDS", "", "TRACKING_ZOOM", "USER_ZOOM", "VENDOR_NEARBY_THRESHOLD_METERS", "OrderStatus", "OrderType", "UserRole", "VendorType", "app_debug"})
public final class Constants {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String IRAQ_PHONE_PREFIX = "+964";
    public static final int IRAQ_PHONE_LENGTH = 10;
    public static final int OTP_LENGTH = 6;
    public static final long OTP_TIMEOUT_SECONDS = 60L;
    public static final double DEFAULT_LATITUDE = 32.0;
    public static final double DEFAULT_LONGITUDE = 44.32;
    public static final double DEFAULT_ZOOM = 14.0;
    public static final double USER_ZOOM = 15.0;
    public static final double TRACKING_ZOOM = 16.0;
    public static final double ORDER_SEARCH_RADIUS_KM = 2.0;
    public static final int VENDOR_NEARBY_THRESHOLD_METERS = 200;
    @org.jetbrains.annotations.NotNull()
    public static final com.ro.water.util.Constants INSTANCE = null;
    
    private Constants() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/ro/water/util/Constants$OrderStatus;", "", "()V", "ACCEPTED", "", "ARRIVED", "ASSIGNED", "CANCELLED_BY_USER", "CANCELLED_BY_VENDOR", "DELIVERED", "FAILED", "NO_VENDOR_AVAILABLE", "ON_THE_WAY", "PENDING", "TIMEOUT", "app_debug"})
    public static final class OrderStatus {
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String PENDING = "PENDING";
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String ASSIGNED = "ASSIGNED";
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String ACCEPTED = "ACCEPTED";
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String ON_THE_WAY = "ON_THE_WAY";
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String ARRIVED = "ARRIVED";
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String DELIVERED = "DELIVERED";
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String CANCELLED_BY_USER = "CANCELLED_BY_USER";
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String CANCELLED_BY_VENDOR = "CANCELLED_BY_VENDOR";
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String NO_VENDOR_AVAILABLE = "NO_VENDOR_AVAILABLE";
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String TIMEOUT = "TIMEOUT";
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String FAILED = "FAILED";
        @org.jetbrains.annotations.NotNull()
        public static final com.ro.water.util.Constants.OrderStatus INSTANCE = null;
        
        private OrderStatus() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/ro/water/util/Constants$OrderType;", "", "()V", "COMPANY", "", "MOBILE_VENDOR", "app_debug"})
    public static final class OrderType {
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String MOBILE_VENDOR = "MOBILE_VENDOR";
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String COMPANY = "COMPANY";
        @org.jetbrains.annotations.NotNull()
        public static final com.ro.water.util.Constants.OrderType INSTANCE = null;
        
        private OrderType() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/ro/water/util/Constants$UserRole;", "", "()V", "COMPANY", "", "CUSTOMER", "VENDOR", "app_debug"})
    public static final class UserRole {
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String CUSTOMER = "CUSTOMER";
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String VENDOR = "VENDOR";
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String COMPANY = "COMPANY";
        @org.jetbrains.annotations.NotNull()
        public static final com.ro.water.util.Constants.UserRole INSTANCE = null;
        
        private UserRole() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/ro/water/util/Constants$VendorType;", "", "()V", "COMPANY", "", "MOBILE", "app_debug"})
    public static final class VendorType {
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String MOBILE = "MOBILE";
        @org.jetbrains.annotations.NotNull()
        public static final java.lang.String COMPANY = "COMPANY";
        @org.jetbrains.annotations.NotNull()
        public static final com.ro.water.util.Constants.VendorType INSTANCE = null;
        
        private VendorType() {
            super();
        }
    }
}