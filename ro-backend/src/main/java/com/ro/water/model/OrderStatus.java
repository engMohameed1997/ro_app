package com.ro.water.model;

public enum OrderStatus {
    PENDING,
    ASSIGNED,
    ACCEPTED,
    ON_THE_WAY,
    ARRIVED,
    DELIVERED,
    CANCELLED_BY_USER,
    CANCELLED_BY_VENDOR,
    NO_VENDOR_AVAILABLE,
    TIMEOUT,
    FAILED
}
