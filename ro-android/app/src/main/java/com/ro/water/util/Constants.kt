package com.ro.water.util

object Constants {
    const val IRAQ_PHONE_PREFIX = "+964"
    const val IRAQ_PHONE_LENGTH = 10
    const val OTP_LENGTH = 6
    const val OTP_TIMEOUT_SECONDS = 60L

    // Default location: Najaf (Hay Maysan)
    const val DEFAULT_LATITUDE = 32.0000
    const val DEFAULT_LONGITUDE = 44.3200
    const val DEFAULT_ZOOM = 14.0
    const val USER_ZOOM = 15.0
    const val TRACKING_ZOOM = 16.0

    const val ORDER_SEARCH_RADIUS_KM = 2.0
    const val VENDOR_NEARBY_THRESHOLD_METERS = 200

    object OrderStatus {
        const val PENDING = "PENDING"
        const val ASSIGNED = "ASSIGNED"
        const val ACCEPTED = "ACCEPTED"
        const val ON_THE_WAY = "ON_THE_WAY"
        const val ARRIVED = "ARRIVED"
        const val DELIVERED = "DELIVERED"
        const val CANCELLED_BY_USER = "CANCELLED_BY_USER"
        const val CANCELLED_BY_VENDOR = "CANCELLED_BY_VENDOR"
        const val NO_VENDOR_AVAILABLE = "NO_VENDOR_AVAILABLE"
        const val TIMEOUT = "TIMEOUT"
        const val FAILED = "FAILED"
    }

    object UserRole {
        const val CUSTOMER = "CUSTOMER"
        const val VENDOR = "VENDOR"
        const val COMPANY = "COMPANY"
    }

    object VendorType {
        const val MOBILE = "MOBILE"
        const val COMPANY = "COMPANY"
    }

    object OrderType {
        const val MOBILE_VENDOR = "MOBILE_VENDOR"
        const val COMPANY = "COMPANY"
    }
}
