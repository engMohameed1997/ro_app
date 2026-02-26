package com.ro.water.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.os.Looper
import android.util.Log
import androidx.core.app.NotificationCompat
import com.google.android.gms.location.*
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.ro.water.R
import kotlinx.coroutines.*
import kotlinx.coroutines.tasks.await
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.util.concurrent.TimeUnit

class LocationService : Service() {

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var locationCallback: LocationCallback
    private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    private val httpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(10, TimeUnit.SECONDS)
            .build()
    }

    companion object {
        const val CHANNEL_ID = "location_channel"
        const val NOTIFICATION_ID = 1001
        const val ACTION_START = "ACTION_START"
        const val ACTION_STOP = "ACTION_STOP"
        private const val TAG = "LocationService"
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        createNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> startLocationUpdates()
            ACTION_STOP -> stopLocationUpdates()
        }
        return START_STICKY
    }

    private fun startLocationUpdates() {
        val notification = createNotification()
        startForeground(NOTIFICATION_ID, notification)

        val locationRequest =
                LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 5000L)
                        .setMinUpdateIntervalMillis(3000L)
                        .build()

        locationCallback =
                object : LocationCallback() {
                    override fun onLocationResult(result: LocationResult) {
                        result.lastLocation?.let { location ->
                            updateLocation(location.latitude, location.longitude)
                        }
                    }
                }

        try {
            fusedLocationClient.requestLocationUpdates(
                    locationRequest,
                    locationCallback,
                    Looper.getMainLooper()
            )
        } catch (e: SecurityException) {
            Log.e(TAG, "Location permission denied", e)
        }
    }

    private fun stopLocationUpdates() {
        if (::locationCallback.isInitialized) {
            fusedLocationClient.removeLocationUpdates(locationCallback)
        }
        // Remove vendor location from Firebase when going offline
        val uid = FirebaseAuth.getInstance().currentUser?.uid
        if (uid != null) {
            FirebaseDatabase.getInstance().getReference("vendor_locations/$uid").removeValue()
        }
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    private fun updateLocation(latitude: Double, longitude: Double) {
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return

        // 1. Update Firebase Realtime DB (for real-time tracking on customer map)
        val database = FirebaseDatabase.getInstance()
        val locationRef = database.getReference("vendor_locations/$uid")
        val locationData =
                mapOf(
                        "vendorId" to uid,
                        "latitude" to latitude,
                        "longitude" to longitude,
                        "timestamp" to System.currentTimeMillis()
                )
        locationRef.setValue(locationData)

        // 2. Update backend API (for persistence in PostgreSQL + auto proximity check)
        serviceScope.launch {
            try {
                val firebaseUser = FirebaseAuth.getInstance().currentUser ?: return@launch
                val tokenResult = firebaseUser.getIdToken(false).await()
                val token = tokenResult.token ?: return@launch

                val json = """{"latitude":$latitude,"longitude":$longitude}"""
                val body = json.toRequestBody("application/json".toMediaType())
                val request =
                        Request.Builder()
                                .url("http://10.0.2.2:8080/api/vendors/location")
                                .put(body)
                                .addHeader("Authorization", "Bearer $token")
                                .build()

                httpClient.newCall(request).execute().close()
            } catch (e: Exception) {
                Log.w(TAG, "Failed to update backend location", e)
            }
        }
    }

    private fun createNotificationChannel() {
        val channel =
                NotificationChannel(CHANNEL_ID, "تتبع الموقع", NotificationManager.IMPORTANCE_LOW)
                        .apply { description = "يتم تتبع موقعك لإظهاره للزبائن" }
        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)
    }

    private fun createNotification(): Notification {
        return NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("مياه RO - البائع")
                .setContentText("أنت متصل ويتم مشاركة موقعك")
                .setSmallIcon(R.drawable.ic_water_drop)
                .setOngoing(true)
                .build()
    }

    override fun onDestroy() {
        super.onDestroy()
        serviceScope.cancel()
        stopLocationUpdates()
    }
}
