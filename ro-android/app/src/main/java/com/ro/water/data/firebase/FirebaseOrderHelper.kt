package com.ro.water.data.firebase

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject
import javax.inject.Singleton

data class OrderStatusUpdate(
    val orderId: Long = 0L,
    val status: String = "",
    val vendorLatitude: Double = 0.0,
    val vendorLongitude: Double = 0.0,
    val estimatedMinutes: Int = 0,
    val vendorFirebaseUid: String = "",
    val timestamp: Long = 0L
)

@Singleton
class FirebaseOrderHelper @Inject constructor(
    private val database: FirebaseDatabase
) {
    private val orderUpdatesRef = database.getReference("order_updates")

    fun updateOrderStatus(orderId: Long, status: String, vendorLat: Double, vendorLng: Double, eta: Int) {
        val update = mapOf(
            "orderId" to orderId,
            "status" to status,
            "vendorLatitude" to vendorLat,
            "vendorLongitude" to vendorLng,
            "estimatedMinutes" to eta,
            "timestamp" to System.currentTimeMillis()
        )
        orderUpdatesRef.child(orderId.toString()).setValue(update)
    }

    fun observeOrderStatus(orderId: Long): Flow<OrderStatusUpdate?> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val update = snapshot.getValue(OrderStatusUpdate::class.java)
                trySend(update)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        orderUpdatesRef.child(orderId.toString()).addValueEventListener(listener)
        awaitClose { orderUpdatesRef.child(orderId.toString()).removeEventListener(listener) }
    }

    fun removeOrderUpdate(orderId: Long) {
        orderUpdatesRef.child(orderId.toString()).removeValue()
    }
}
