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

data class VendorLocation(
    val vendorId: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val timestamp: Long = 0L
)

@Singleton
class FirebaseLocationHelper @Inject constructor(
    private val database: FirebaseDatabase
) {
    private val vendorLocationsRef = database.getReference("vendor_locations")

    fun updateVendorLocation(vendorId: String, latitude: Double, longitude: Double) {
        val locationData = mapOf(
            "vendorId" to vendorId,
            "latitude" to latitude,
            "longitude" to longitude,
            "timestamp" to System.currentTimeMillis()
        )
        vendorLocationsRef.child(vendorId).setValue(locationData)
    }

    fun observeVendorLocation(vendorId: String): Flow<VendorLocation?> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val location = snapshot.getValue(VendorLocation::class.java)
                trySend(location)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        vendorLocationsRef.child(vendorId).addValueEventListener(listener)
        awaitClose { vendorLocationsRef.child(vendorId).removeEventListener(listener) }
    }

    fun observeAllVendorLocations(): Flow<List<VendorLocation>> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val locations = mutableListOf<VendorLocation>()
                snapshot.children.forEach { child ->
                    child.getValue(VendorLocation::class.java)?.let {
                        locations.add(it)
                    }
                }
                trySend(locations)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        vendorLocationsRef.addValueEventListener(listener)
        awaitClose { vendorLocationsRef.removeEventListener(listener) }
    }

    fun removeVendorLocation(vendorId: String) {
        vendorLocationsRef.child(vendorId).removeValue()
    }
}
