package com.ro.water.ui.order

import android.graphics.Color as AndroidColor
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import com.ro.water.R
import com.ro.water.ui.theme.*
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.OnlineTileSourceBase
import org.osmdroid.util.BoundingBox
import org.osmdroid.util.GeoPoint
import org.osmdroid.util.MapTileIndex
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.Polyline

// OpenCycleMap tile source
private val CYCLE_MAP_SOURCE =
        object :
                OnlineTileSourceBase(
                        "OpenCycleMap",
                        0,
                        19,
                        256,
                        ".png",
                        arrayOf("https://tile.thunderforest.com/cycle/")
                ) {
            override fun getTileURLString(pMapTileIndex: Long): String {
                val zoom = MapTileIndex.getZoom(pMapTileIndex)
                val x = MapTileIndex.getX(pMapTileIndex)
                val y = MapTileIndex.getY(pMapTileIndex)
                return "${baseUrl}$zoom/$x/$y.png?apikey=6170aad10dfd42a38d4d8c709a536f38"
            }
        }

// Iraq boundaries
private val IRAQ_BOUNDS = BoundingBox(37.38, 48.57, 29.06, 38.79)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderTrackingScreen(
        orderId: Long,
        onOrderCompleted: () -> Unit,
        onBack: () -> Unit,
        viewModel: OrderTrackingViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val state by viewModel.uiState.collectAsState()
    val order = state.order
    var mapViewRef by remember { mutableStateOf<MapView?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) { Configuration.getInstance().userAgentValue = context.packageName }

    // Show errors
    LaunchedEffect(state.error) { state.error?.let { snackbarHostState.showSnackbar(it) } }

    // Update map when order data or vendor live location changes
    val vendorLive = state.vendorLiveLocation
    LaunchedEffect(order, vendorLive, state.realtimeUpdate) {
        val map = mapViewRef ?: return@LaunchedEffect
        if (order == null) return@LaunchedEffect

        map.overlays.clear()
        val markerIcon = ContextCompat.getDrawable(context, R.drawable.ic_water_drop)

        val custLat = order.customerLatitude ?: return@LaunchedEffect
        val custLng = order.customerLongitude ?: return@LaunchedEffect
        val customerGeo = GeoPoint(custLat, custLng)

        // Customer marker
        val customerMarker =
                Marker(map).apply {
                    position = customerGeo
                    setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                    title = "موقعك"
                }
        map.overlays.add(customerMarker)

        // Vendor marker + route - prefer live GPS > realtime update > order snapshot
        val vLat =
                vendorLive?.latitude
                        ?: state.realtimeUpdate?.vendorLatitude?.takeIf { it != 0.0 }
                                ?: order.vendorLatitude
        val vLng =
                vendorLive?.longitude
                        ?: state.realtimeUpdate?.vendorLongitude?.takeIf { it != 0.0 }
                                ?: order.vendorLongitude

        if (vLat != null && vLng != null && vLat != 0.0) {
            val vendorGeo = GeoPoint(vLat, vLng)
            val vendorMarker =
                    Marker(map).apply {
                        position = vendorGeo
                        setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                        title = order.vendorName ?: "البائع"
                        if (markerIcon != null) icon = markerIcon
                    }
            map.overlays.add(vendorMarker)

            // Draw route line between vendor and customer
            val routeLine =
                    Polyline().apply {
                        addPoint(vendorGeo)
                        addPoint(customerGeo)
                        outlinePaint.color = AndroidColor.parseColor("#1E88E5")
                        outlinePaint.strokeWidth = 8f
                    }
            map.overlays.add(routeLine)

            // Zoom to fit both markers
            val minLat = minOf(custLat, vLat)
            val maxLat = maxOf(custLat, vLat)
            val minLng = minOf(custLng, vLng)
            val maxLng = maxOf(custLng, vLng)
            val boundingBox =
                    org.osmdroid.util.BoundingBox(
                            maxLat + 0.005,
                            maxLng + 0.005,
                            minLat - 0.005,
                            minLng - 0.005
                    )
            map.zoomToBoundingBox(boundingBox, true, 80)
        } else {
            map.controller.setCenter(customerGeo)
            map.controller.setZoom(16.0)
        }

        map.invalidate()
    }

    // Derive display values - prefer realtime data over API data
    val orderStatus =
            state.realtimeUpdate?.status?.takeIf { it.isNotBlank() } ?: order?.status ?: "PENDING"
    val vendorName = order?.vendorName ?: "بانتظار بائع..."
    val estimatedMinutes =
            state.realtimeUpdate?.estimatedMinutes?.takeIf { it > 0 }
                    ?: order?.estimatedMinutes ?: 0
    val quantity = order?.quantity ?: 0
    val totalPrice = order?.totalPrice

    Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                TopAppBar(
                        title = { Text("تتبع الطلب #$orderId") },
                        navigationIcon = {
                            IconButton(onClick = onBack) {
                                Icon(Icons.Default.ArrowBack, contentDescription = "رجوع")
                            }
                        }
                )
            }
    ) { paddingValues ->
        if (state.isLoading) {
            Box(
                    Modifier.fillMaxSize().padding(paddingValues),
                    contentAlignment = Alignment.Center
            ) { CircularProgressIndicator(color = WaterBlue) }
            return@Scaffold
        }

        Column(Modifier.fillMaxSize().padding(paddingValues)) {
            // Map - top half
            Box(Modifier.fillMaxWidth().weight(1f)) {
                AndroidView(
                        modifier = Modifier.fillMaxSize(),
                        factory = { ctx ->
                            MapView(ctx).apply {
                                setTileSource(CYCLE_MAP_SOURCE)
                                setMultiTouchControls(true)
                                setScrollableAreaLimitDouble(IRAQ_BOUNDS)
                                minZoomLevel = 6.0
                                controller.setZoom(16.0)
                                // Default: Najaf (Hay Maysan)
                                controller.setCenter(GeoPoint(32.0000, 44.3200))
                                invalidate()
                                mapViewRef = this
                            }
                        },
                        update = { it.onResume() }
                )
            }

            // Order info - bottom half
            Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(Modifier.fillMaxWidth().padding(24.dp)) {
                    // Status Badge
                    val (statusText, statusColor) =
                            when (orderStatus) {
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

                    Card(
                            shape = RoundedCornerShape(12.dp),
                            colors =
                                    CardDefaults.cardColors(
                                            containerColor = statusColor.copy(alpha = 0.1f)
                                    )
                    ) {
                        Text(
                                statusText,
                                Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                style = MaterialTheme.typography.labelLarge,
                                color = statusColor
                        )
                    }

                    Spacer(Modifier.height(16.dp))

                    // Vendor Info
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                                Icons.Default.Person,
                                null,
                                tint = WaterBlue,
                                modifier = Modifier.size(40.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(vendorName, style = MaterialTheme.typography.titleMedium)
                            if (quantity > 0) {
                                Text(
                                        "$quantity غالون" +
                                                (totalPrice?.let { " - ${it.toInt()} د.ع" } ?: ""),
                                        style = MaterialTheme.typography.bodySmall,
                                        color =
                                                MaterialTheme.colorScheme.onSurface.copy(
                                                        alpha = 0.6f
                                                )
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(16.dp))

                    // ETA
                    if (estimatedMinutes > 0 &&
                                    orderStatus != "DELIVERED" &&
                                    orderStatus !in
                                            listOf(
                                                    "CANCELLED_BY_USER",
                                                    "CANCELLED_BY_VENDOR",
                                                    "NO_VENDOR_AVAILABLE",
                                                    "FAILED"
                                            )
                    ) {
                        Card(
                                Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors =
                                        CardDefaults.cardColors(
                                                containerColor = WaterBlue.copy(alpha = 0.08f)
                                        )
                        ) {
                            Row(
                                    Modifier.fillMaxWidth().padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.Timer, null, tint = WaterBlue)
                                Spacer(Modifier.width(12.dp))
                                Column {
                                    Text(
                                            "الوقت المتوقع للوصول",
                                            style = MaterialTheme.typography.bodySmall,
                                            color =
                                                    MaterialTheme.colorScheme.onSurface.copy(
                                                            alpha = 0.6f
                                                    )
                                    )
                                    Text(
                                            "$estimatedMinutes دقيقة",
                                            style = MaterialTheme.typography.titleLarge,
                                            color = WaterBlue
                                    )
                                }
                            }
                        }
                        Spacer(Modifier.height(16.dp))
                    }

                    // Cancel button
                    if (orderStatus in listOf("PENDING", "ACCEPTED", "NO_VENDOR_AVAILABLE")) {
                        OutlinedButton(
                                onClick = { viewModel.cancelOrder() },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors =
                                        ButtonDefaults.outlinedButtonColors(
                                                contentColor = ErrorRed
                                        ),
                                enabled = !state.isCancelling
                        ) {
                            if (state.isCancelling) {
                                CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
                            } else {
                                Text("إلغاء الطلب")
                            }
                        }
                    }

                    // Complete → go to rating
                    if (orderStatus == "DELIVERED") {
                        Button(
                                onClick = onOrderCompleted,
                                modifier = Modifier.fillMaxWidth().height(56.dp),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)
                        ) {
                            Icon(Icons.Default.Star, null)
                            Spacer(Modifier.width(8.dp))
                            Text("تقييم الخدمة", style = MaterialTheme.typography.titleMedium)
                        }
                    }
                }
            }
        }
    }
}
