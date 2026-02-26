package com.ro.water.service

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.media.RingtoneManager
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.ro.water.R
import com.ro.water.ui.MainActivity

class RoFirebaseMessagingService : FirebaseMessagingService() {

    companion object {
        const val CHANNEL_ID_ORDERS = "orders_channel"
        const val CHANNEL_ID_TRACKING = "tracking_channel"
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        sendTokenToBackend(token)
    }

    private fun sendTokenToBackend(fcmToken: String) {
        val firebaseUser = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser ?: return
        firebaseUser.getIdToken(false).addOnSuccessListener { result ->
            val authToken = result.token ?: return@addOnSuccessListener
            Thread {
                        // Send to user endpoint (works for all users)
                        try {
                            val url =
                                    java.net.URL(
                                            "http://10.0.2.2:8080/api/users/me/fcm-token?token=$fcmToken"
                                    )
                            val conn = url.openConnection() as java.net.HttpURLConnection
                            conn.requestMethod = "PUT"
                            conn.setRequestProperty("Authorization", "Bearer $authToken")
                            conn.doOutput = false
                            conn.responseCode
                            conn.disconnect()
                        } catch (_: Exception) {}
                        // Also send to vendor endpoint (only works if user is a vendor)
                        try {
                            val url =
                                    java.net.URL(
                                            "http://10.0.2.2:8080/api/vendors/fcm-token?token=$fcmToken"
                                    )
                            val conn = url.openConnection() as java.net.HttpURLConnection
                            conn.requestMethod = "PUT"
                            conn.setRequestProperty("Authorization", "Bearer $authToken")
                            conn.doOutput = false
                            conn.responseCode
                            conn.disconnect()
                        } catch (_: Exception) {}
                    }
                    .start()
        }
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)

        val data = message.data
        val type = data["type"] ?: ""
        val orderId = data["orderId"] ?: ""

        when (type) {
            "NEW_ORDER" -> {
                val customerName = data["customerName"] ?: "زبون"
                showNotification(
                        channelId = CHANNEL_ID_ORDERS,
                        title = "طلب جديد! 💧",
                        body = "طلب ماء جديد من $customerName",
                        notificationId = orderId.hashCode()
                )
            }
            "ORDER_ACCEPTED" -> {
                val vendorName = data["vendorName"] ?: "البائع"
                showNotification(
                        channelId = CHANNEL_ID_TRACKING,
                        title = "تم قبول طلبك! ✅",
                        body = "$vendorName في طريقه إليك",
                        notificationId = orderId.hashCode()
                )
            }
            "VENDOR_NEARBY" -> {
                showNotification(
                        channelId = CHANNEL_ID_TRACKING,
                        title = "البائع وصل! 🚗",
                        body = "يرجى الخروج لاستلام الطلب",
                        notificationId = orderId.hashCode()
                )
            }
            "ORDER_DELIVERED" -> {
                showNotification(
                        channelId = CHANNEL_ID_TRACKING,
                        title = "تم التوصيل! 🎉",
                        body = "تم إكمال الطلب بنجاح، يرجى تقييم الخدمة",
                        notificationId = orderId.hashCode()
                )
            }
            "NO_VENDOR_AVAILABLE" -> {
                showNotification(
                        channelId = CHANNEL_ID_ORDERS,
                        title = "لا يوجد بائعين متاحين 😔",
                        body = "عذراً، لا يوجد بائعين قريبين. يمكنك إعادة المحاولة لاحقاً",
                        notificationId = orderId.hashCode()
                )
            }
            "VENDOR_CANCELLED" -> {
                showNotification(
                        channelId = CHANNEL_ID_TRACKING,
                        title = "تم إلغاء الطلب من البائع ❌",
                        body = "عذراً، البائع ألغى الطلب. جارٍ البحث عن بائع آخر",
                        notificationId = orderId.hashCode()
                )
            }
            "ORDER_CANCELLED_BY_USER" -> {
                showNotification(
                        channelId = CHANNEL_ID_ORDERS,
                        title = "تم إلغاء الطلب ❌",
                        body = "الزبون ألغى الطلب #$orderId",
                        notificationId = orderId.hashCode()
                )
            }
        }
    }

    private fun showNotification(
            channelId: String,
            title: String,
            body: String,
            notificationId: Int
    ) {
        createNotificationChannel(channelId)

        val intent =
                Intent(this, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                }
        val pendingIntent = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_IMMUTABLE)

        val sound = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)

        val notification =
                NotificationCompat.Builder(this, channelId)
                        .setContentTitle(title)
                        .setContentText(body)
                        .setSmallIcon(R.drawable.ic_water_drop)
                        .setAutoCancel(true)
                        .setSound(sound)
                        .setVibrate(longArrayOf(0, 500, 200, 500))
                        .setPriority(NotificationCompat.PRIORITY_HIGH)
                        .setContentIntent(pendingIntent)
                        .build()

        val manager = getSystemService(NotificationManager::class.java)
        manager.notify(notificationId, notification)
    }

    private fun createNotificationChannel(channelId: String) {
        val (name, description) =
                when (channelId) {
                    CHANNEL_ID_ORDERS -> "الطلبات الجديدة" to "إشعارات الطلبات الجديدة من الزبائن"
                    CHANNEL_ID_TRACKING -> "تتبع الطلبات" to "إشعارات حالة الطلب والتتبع"
                    else -> "عام" to "إشعارات عامة"
                }

        val channel =
                NotificationChannel(channelId, name, NotificationManager.IMPORTANCE_HIGH).apply {
                    this.description = description
                    enableVibration(true)
                }

        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)
    }
}
