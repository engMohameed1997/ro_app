package com.ro.water.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ro.water.ui.theme.*

@Composable
fun StatusBadge(status: String, modifier: Modifier = Modifier) {
    val (text, color) = getStatusInfo(status)

    Card(
            modifier = modifier,
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f))
    ) {
        Text(
                text = text,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                style = MaterialTheme.typography.labelLarge,
                color = color
        )
    }
}

fun getStatusInfo(status: String): Pair<String, Color> {
    return when (status) {
        "PENDING" -> "بانتظار القبول" to WarningOrange
        "ASSIGNED" -> "تم تعيين بائع" to WaterBlue
        "ACCEPTED" -> "تم القبول" to WaterBlue
        "ON_THE_WAY" -> "في الطريق" to WaterCyan
        "ARRIVED" -> "البائع وصل!" to SuccessGreen
        "DELIVERED" -> "تم التوصيل" to SuccessGreen
        "CANCELLED_BY_USER" -> "ملغي من الزبون" to ErrorRed
        "CANCELLED_BY_VENDOR" -> "ملغي من البائع" to ErrorRed
        "NO_VENDOR_AVAILABLE" -> "لا يوجد بائعين" to WarningOrange
        "TIMEOUT" -> "انتهت المهلة" to WarningOrange
        "FAILED" -> "فشل التوصيل" to ErrorRed
        else -> "غير معروف" to ErrorRed
    }
}
