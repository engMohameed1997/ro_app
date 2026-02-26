package com.ro.water.service;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class FirebaseRealtimeService {

    private final DatabaseReference orderUpdatesRef;

    public FirebaseRealtimeService() {
        this.orderUpdatesRef = FirebaseDatabase.getInstance().getReference("order_updates");
    }

    public void pushOrderStatusUpdate(Long orderId, String status,
                                       Double vendorLat, Double vendorLng,
                                       Integer estimatedMinutes,
                                       String vendorFirebaseUid) {
        try {
            Map<String, Object> update = new HashMap<>();
            update.put("orderId", orderId);
            update.put("status", status);
            update.put("vendorLatitude", vendorLat != null ? vendorLat : 0.0);
            update.put("vendorLongitude", vendorLng != null ? vendorLng : 0.0);
            update.put("estimatedMinutes", estimatedMinutes != null ? estimatedMinutes : 0);
            update.put("vendorFirebaseUid", vendorFirebaseUid != null ? vendorFirebaseUid : "");
            update.put("timestamp", System.currentTimeMillis());

            orderUpdatesRef.child(orderId.toString()).setValueAsync(update);
            log.info("Pushed order status update to Firebase: orderId={}, status={}", orderId, status);
        } catch (Exception e) {
            log.error("Failed to push order status to Firebase: {}", e.getMessage());
        }
    }

    public void removeOrderUpdate(Long orderId) {
        try {
            orderUpdatesRef.child(orderId.toString()).removeValueAsync();
        } catch (Exception e) {
            log.error("Failed to remove order update from Firebase: {}", e.getMessage());
        }
    }
}
