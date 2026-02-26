package com.ro.water.service;

import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final FirebaseMessaging firebaseMessaging;

    public void sendOrderNotification(String fcmToken, Long orderId,
                                       String customerName, String address) {
        String title = "طلب جديد! 🚰";
        String body = (customerName != null ? customerName : "زبون") + " يريد ماء";
        if (address != null) body += " - " + address;

        sendNotification(fcmToken, title, body,
                Map.of("type", "NEW_ORDER", "orderId", orderId.toString()));
    }

    public void sendOrderAcceptedNotification(String fcmToken, Long orderId,
                                               String vendorName, int estimatedMinutes) {
        String title = "تم قبول طلبك! ✅";
        String body = (vendorName != null ? vendorName : "بائع") +
                " في طريقه إليك - الوقت المتوقع: " + estimatedMinutes + " دقيقة";

        sendNotification(fcmToken, title, body,
                Map.of("type", "ORDER_ACCEPTED", "orderId", orderId.toString(),
                        "estimatedMinutes", String.valueOf(estimatedMinutes)));
    }

    public void sendVendorNearbyNotification(String fcmToken, Long orderId, String vendorName) {
        String title = "البائع وصل! 📍";
        String body = (vendorName != null ? vendorName : "البائع") + " وصل إلى موقعك";

        sendNotification(fcmToken, title, body,
                Map.of("type", "VENDOR_ARRIVED", "orderId", orderId.toString()));
    }

    public void sendOrderDeliveredNotification(String fcmToken, Long orderId) {
        String title = "تم التوصيل! 🎉";
        String body = "تم توصيل طلبك بنجاح - يرجى تقييم الخدمة";

        sendNotification(fcmToken, title, body,
                Map.of("type", "ORDER_DELIVERED", "orderId", orderId.toString()));
    }

    public void sendNoVendorAvailableNotification(String fcmToken, Long orderId) {
        String title = "لا يوجد بائعين 😔";
        String body = "عذراً، لا يوجد بائعون متاحون بالقرب منك حالياً. حاول مرة أخرى لاحقاً.";

        sendNotification(fcmToken, title, body,
                Map.of("type", "NO_VENDOR_AVAILABLE", "orderId", orderId.toString()));
    }

    public void sendVendorCancelledNotification(String fcmToken, Long orderId) {
        String title = "تم إلغاء الطلب من البائع ❌";
        String body = "البائع ألغى الطلب #" + orderId + " - سنبحث عن بائع آخر لك";

        sendNotification(fcmToken, title, body,
                Map.of("type", "ORDER_CANCELLED_BY_VENDOR", "orderId", orderId.toString()));
    }

    public void sendNotification(String fcmToken, String title, String body, Map<String, String> data) {
        try {
            Message.Builder builder = Message.builder()
                    .setToken(fcmToken)
                    .setNotification(Notification.builder()
                            .setTitle(title)
                            .setBody(body)
                            .build());

            if (data != null) {
                builder.putAllData(data);
            }

            String messageId = firebaseMessaging.send(builder.build());
            log.info("FCM notification sent: messageId={}, title={}", messageId, title);
        } catch (Exception e) {
            log.error("Failed to send FCM notification to {}: {}", fcmToken, e.getMessage());
        }
    }
}
