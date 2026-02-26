package com.ro.water.data.repository;

import com.ro.water.data.api.RoApiService;
import com.ro.water.data.model.*;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004JB\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u000f\u0010\u0010J.\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0012\u0010\u0013J$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0006H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001a\u0010\u001bJ$\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00062\u0006\u0010\u001e\u001a\u00020\u000eH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001f\u0010\u0013J,\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b!\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006#"}, d2 = {"Lcom/ro/water/data/repository/VendorRepository;", "", "apiService", "Lcom/ro/water/data/api/RoApiService;", "(Lcom/ro/water/data/api/RoApiService;)V", "getNearbyVendors", "Lkotlin/Result;", "", "Lcom/ro/water/data/model/Vendor;", "lat", "", "lng", "radiusKm", "type", "", "getNearbyVendors-yxL6bBk", "(DDDLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOnlineVendors", "getOnlineVendors-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerVendor", "request", "Lcom/ro/water/data/model/VendorRegisterRequest;", "registerVendor-gIAlu-s", "(Lcom/ro/water/data/model/VendorRegisterRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleOnline", "toggleOnline-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateFcmToken", "", "token", "updateFcmToken-gIAlu-s", "updateLocation", "updateLocation-0E7RQCE", "(DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class VendorRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.ro.water.data.api.RoApiService apiService = null;
    
    @javax.inject.Inject()
    public VendorRepository(@org.jetbrains.annotations.NotNull()
    com.ro.water.data.api.RoApiService apiService) {
        super();
    }
}