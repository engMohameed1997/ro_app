package com.ro.water.ui.map

import android.Manifest
import android.annotation.SuppressLint
import android.graphics.drawable.Drawable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import com.ro.water.R
import com.ro.water.data.model.Vendor
import com.ro.water.ui.theme.*
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.OnlineTileSourceBase
import org.osmdroid.util.GeoPoint
import org.osmdroid.util.MapTileIndex
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay

private val CYCLE_MAP_TILE_SOURCE =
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
private val IRAQ_BOUNDS = org.osmdroid.util.BoundingBox(37.38, 48.57, 29.06, 38.79)

@SuppressLint("MissingPermission")
@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun MapScreen(
        orderType: String,
        onOrderCreated: (Long) -> Unit,
        onBack: () -> Unit,
        viewModel: MapViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    // Default location: Najaf (Hay Maysan)
    val najafFallback = GeoPoint(32.0000, 44.3200)
    val mapState by viewModel.uiState.collectAsState()

    var userLocation by remember { mutableStateOf<GeoPoint?>(null) }
    var showOrderSheet by remember { mutableStateOf(false) }
    var quantity by remember { mutableIntStateOf(1) }
    var notes by remember { mutableStateOf("") }
    var selectedVendor by remember { mutableStateOf<Vendor?>(null) }
    var mapViewRef by remember { mutableStateOf<MapView?>(null) }

    val snackbarHostState = remember { SnackbarHostState() }
    val title = if (orderType == "MOBILE_VENDOR") "بائعون متجولون" else "شركات التوصيل"

    val locationPermissions =
            rememberMultiplePermissionsState(
                    permissions =
                            listOf(
                                    Manifest.permission.ACCESS_FINE_LOCATION,
                                    Manifest.permission.ACCESS_COARSE_LOCATION
                            )
            )

    LaunchedEffect(Unit) { Configuration.getInstance().userAgentValue = context.packageName }

    LaunchedEffect(Unit) {
        if (!locationPermissions.allPermissionsGranted) {
            locationPermissions.launchMultiplePermissionRequest()
        }
    }

    // Get user location and load real vendors
    LaunchedEffect(locationPermissions.allPermissionsGranted) {
        if (locationPermissions.allPermissionsGranted) {
            val fusedClient = LocationServices.getFusedLocationProviderClient(context)

            // Step 1: Try lastLocation for instant initial position
            try {
                fusedClient.lastLocation.addOnSuccessListener { lastLoc ->
                    if (lastLoc != null && userLocation == null) {
                        val geoPoint = GeoPoint(lastLoc.latitude, lastLoc.longitude)
                        userLocation = geoPoint
                        mapViewRef?.controller?.animateTo(geoPoint)
                        mapViewRef?.controller?.setZoom(15.0)
                        viewModel.loadNearbyVendors(lastLoc.latitude, lastLoc.longitude, orderType)
                    }
                }
            } catch (_: SecurityException) {}

            // Step 2: Get high-accuracy current location (overrides lastLocation)
            val cancellationToken = CancellationTokenSource()
            try {
                fusedClient.getCurrentLocation(
                                Priority.PRIORITY_HIGH_ACCURACY,
                                cancellationToken.token
                        )
                        .addOnSuccessListener { location ->
                            if (location != null) {
                                val geoPoint = GeoPoint(location.latitude, location.longitude)
                                userLocation = geoPoint
                                mapViewRef?.controller?.animateTo(geoPoint)
                                mapViewRef?.controller?.setZoom(15.0)
                                viewModel.loadNearbyVendors(
                                        location.latitude,
                                        location.longitude,
                                        orderType
                                )
                            }
                        }
            } catch (_: SecurityException) {}
        }
    }

    // Navigate when order is created
    LaunchedEffect(mapState.createdOrder) {
        mapState.createdOrder?.let { order ->
            viewModel.clearCreatedOrder()
            showOrderSheet = false
            onOrderCreated(order.id)
        }
    }

    // Show errors
    LaunchedEffect(mapState.error) {
        mapState.error?.let { error ->
            snackbarHostState.showSnackbar(error)
            viewModel.clearError()
        }
    }

    // Update map markers when vendors change
    LaunchedEffect(mapState.vendors) {
        val map = mapViewRef ?: return@LaunchedEffect
        // Remove old vendor markers (keep index 0 = MyLocationOverlay)
        val overlaysToKeep = map.overlays.filterIsInstance<MyLocationNewOverlay>()
        map.overlays.clear()
        map.overlays.addAll(overlaysToKeep)

        val markerIcon: Drawable? = ContextCompat.getDrawable(context, R.drawable.ic_water_drop)

        mapState.vendors.forEach { vendor ->
            val lat = vendor.currentLatitude ?: return@forEach
            val lng = vendor.currentLongitude ?: return@forEach
            val marker =
                    Marker(map).apply {
                        position = GeoPoint(lat, lng)
                        setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                        this.title = vendor.companyName ?: vendor.name ?: "بائع ماء"
                        snippet = buildString {
                            if (vendor.type == "COMPANY") append("شركة") else append("متجول")
                            vendor.pricePerUnit?.let { append(" - ${it.toInt()} د.ع/غالون") }
                            vendor.averageRating?.let { if (it > 0) append(" ⭐ $it") }
                        }
                        if (markerIcon != null) icon = markerIcon
                        setOnMarkerClickListener { _, _ ->
                            selectedVendor = vendor
                            showOrderSheet = true
                            true
                        }
                    }
            map.overlays.add(marker)
        }
        map.invalidate()
    }

    if (!locationPermissions.allPermissionsGranted) {
        Box(
                modifier =
                        Modifier.fillMaxSize()
                                .background(
                                        Brush.verticalGradient(listOf(WaterBlue, WaterBlueDark))
                                ),
                contentAlignment = Alignment.Center
        ) {
            Card(
                    modifier = Modifier.fillMaxWidth().padding(32.dp),
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                        modifier = Modifier.padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.LocationOn, null, Modifier.size(64.dp), tint = WaterBlue)
                    Spacer(Modifier.height(16.dp))
                    Text(
                            "صلاحية الموقع مطلوبة",
                            style = MaterialTheme.typography.headlineSmall,
                            textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                            "نحتاج الوصول إلى موقعك لعرض البائعين القريبين منك وتوصيل الماء إلى موقعك بدقة",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                            textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(24.dp))
                    Button(
                            onClick = { locationPermissions.launchMultiplePermissionRequest() },
                            modifier = Modifier.fillMaxWidth().height(52.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = WaterBlue)
                    ) {
                        Icon(Icons.Default.MyLocation, null)
                        Spacer(Modifier.width(8.dp))
                        Text("السماح بالوصول إلى الموقع")
                    }
                    Spacer(Modifier.height(12.dp))
                    TextButton(onClick = onBack) {
                        Text("رجوع", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                    }
                }
            }
        }
        return
    }

    Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                TopAppBar(
                        title = { Text(title) },
                        navigationIcon = {
                            IconButton(onClick = onBack) {
                                Icon(Icons.Default.ArrowBack, contentDescription = "رجوع")
                            }
                        }
                )
            },
            floatingActionButton = {
                Column(horizontalAlignment = Alignment.End) {
                    FloatingActionButton(
                            onClick = {
                                userLocation?.let { loc ->
                                    mapViewRef?.controller?.animateTo(loc)
                                    mapViewRef?.controller?.setZoom(15.0)
                                }
                            },
                            containerColor = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.size(48.dp)
                    ) { Icon(Icons.Default.MyLocation, "موقعي", tint = WaterBlue) }
                    Spacer(Modifier.height(12.dp))
                    ExtendedFloatingActionButton(
                            onClick = {
                                selectedVendor = null
                                showOrderSheet = true
                            },
                            containerColor = WaterBlue,
                            contentColor = OnPrimaryLight,
                            shape = RoundedCornerShape(16.dp)
                    ) {
                        Icon(Icons.Default.WaterDrop, null)
                        Spacer(Modifier.width(8.dp))
                        Text("اطلب ماء الآن")
                    }
                }
            }
    ) { paddingValues ->
        Box(Modifier.fillMaxSize().padding(paddingValues)) {
            AndroidView(
                    modifier = Modifier.fillMaxSize(),
                    factory = { ctx ->
                        MapView(ctx).apply {
                            setTileSource(CYCLE_MAP_TILE_SOURCE)
                            setMultiTouchControls(true)
                            setBuiltInZoomControls(true)
                            setScrollableAreaLimitDouble(IRAQ_BOUNDS)
                            minZoomLevel = 6.0
                            val startPoint = userLocation ?: najafFallback
                            controller.setZoom(if (userLocation != null) 15.0 else 14.0)
                            controller.setCenter(startPoint)
                            val myLocationOverlay =
                                    MyLocationNewOverlay(GpsMyLocationProvider(ctx), this).apply {
                                        enableMyLocation()
                                        enableFollowLocation()
                                    }
                            overlays.add(myLocationOverlay)
                            invalidate()
                            mapViewRef = this
                        }
                    },
                    update = { it.onResume() }
            )

            // Vendor count + loading indicator
            Card(
                    modifier = Modifier.fillMaxWidth().padding(16.dp).align(Alignment.TopCenter),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Row(
                        Modifier.fillMaxWidth().padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                ) {
                    if (mapState.isLoadingVendors) {
                        CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
                        Spacer(Modifier.width(8.dp))
                        Text(
                                "جارٍ البحث عن بائعين قريبين...",
                                style = MaterialTheme.typography.bodySmall
                        )
                    } else {
                        Icon(
                                Icons.Default.Info,
                                null,
                                tint = WaterBlue,
                                modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        val count = mapState.vendors.size
                        Text(
                                text =
                                        if (count > 0) "تم العثور على $count بائع قريب منك"
                                        else "لا يوجد بائعون متصلون حالياً",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }
                }
            }
        }
    }

    // Order Bottom Sheet
    if (showOrderSheet) {
        ModalBottomSheet(
                onDismissRequest = { showOrderSheet = false },
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
        ) {
            Column(Modifier.fillMaxWidth().padding(24.dp)) {
                Text("طلب ماء جديد", style = MaterialTheme.typography.headlineMedium)

                // Show selected vendor info
                selectedVendor?.let { vendor ->
                    Spacer(Modifier.height(12.dp))
                    Card(
                            Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors =
                                    CardDefaults.cardColors(
                                            containerColor = WaterBlue.copy(alpha = 0.08f)
                                    )
                    ) {
                        Row(
                                Modifier.fillMaxWidth().padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.Person, null, tint = WaterBlue)
                            Spacer(Modifier.width(8.dp))
                            Column(Modifier.weight(1f)) {
                                Text(
                                        vendor.companyName ?: vendor.name ?: "بائع",
                                        style = MaterialTheme.typography.titleSmall
                                )
                                vendor.pricePerUnit?.let {
                                    Text(
                                            "${it.toInt()} د.ع/غالون",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = WaterBlue
                                    )
                                }
                            }
                            vendor.averageRating?.let {
                                if (it > 0) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                                Icons.Default.Star,
                                                null,
                                                tint = StarYellow,
                                                modifier = Modifier.size(16.dp)
                                        )
                                        Text("$it", style = MaterialTheme.typography.labelMedium)
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(Modifier.height(20.dp))
                Text("الكمية (غالون)", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    FilledIconButton(
                            onClick = { if (quantity > 1) quantity-- },
                            colors =
                                    IconButtonDefaults.filledIconButtonColors(
                                            containerColor = WaterBlue.copy(alpha = 0.1f)
                                    )
                    ) { Icon(Icons.Default.Remove, "أقل", tint = WaterBlue) }
                    Text("$quantity", style = MaterialTheme.typography.headlineMedium)
                    FilledIconButton(
                            onClick = { quantity++ },
                            colors =
                                    IconButtonDefaults.filledIconButtonColors(
                                            containerColor = WaterBlue.copy(alpha = 0.1f)
                                    )
                    ) { Icon(Icons.Default.Add, "أكثر", tint = WaterBlue) }
                }

                // Show estimated price
                selectedVendor?.pricePerUnit?.let { price ->
                    Spacer(Modifier.height(8.dp))
                    Text(
                            "السعر التقديري: ${(price * quantity).toInt()} د.ع",
                            style = MaterialTheme.typography.titleSmall,
                            color = WaterBlue
                    )
                }

                Spacer(Modifier.height(16.dp))
                OutlinedTextField(
                        value = notes,
                        onValueChange = { notes = it },
                        label = { Text("ملاحظات (اختياري)") },
                        placeholder = { Text("مثال: الطابق الثالث، باب رقم 5") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        maxLines = 2
                )
                Spacer(Modifier.height(24.dp))

                Button(
                        onClick = {
                            val loc = userLocation ?: najafFallback
                            viewModel.createOrder(
                                    orderType = orderType,
                                    vendorId = selectedVendor?.id,
                                    customerLatitude = loc.latitude,
                                    customerLongitude = loc.longitude,
                                    customerAddress = notes.takeIf { it.isNotBlank() },
                                    quantity = quantity,
                                    notes = notes.takeIf { it.isNotBlank() }
                            )
                        },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = WaterBlue),
                        enabled = !mapState.isCreatingOrder
                ) {
                    if (mapState.isCreatingOrder) {
                        CircularProgressIndicator(Modifier.size(24.dp), color = OnPrimaryLight)
                    } else {
                        Icon(Icons.Default.ShoppingCart, null)
                        Spacer(Modifier.width(8.dp))
                        Text("تأكيد الطلب", style = MaterialTheme.typography.titleMedium)
                    }
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}
