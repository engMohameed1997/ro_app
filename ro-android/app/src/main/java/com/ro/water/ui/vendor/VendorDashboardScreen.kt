package com.ro.water.ui.vendor

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.ro.water.data.model.Order
import com.ro.water.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VendorDashboardScreen(
        onBack: () -> Unit,
        viewModel: VendorDashboardViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val state by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    // Start polling for new orders
    LaunchedEffect(Unit) { viewModel.startPolling() }

    LaunchedEffect(state.message) {
        state.message?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearMessage()
        }
    }
    LaunchedEffect(state.error) {
        state.error?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearError()
        }
    }

    Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                TopAppBar(
                        title = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.WaterDrop, null, tint = WaterBlue)
                                Spacer(Modifier.width(8.dp))
                                Text("لوحة البائع")
                            }
                        },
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

        LazyColumn(
                modifier =
                        Modifier.fillMaxSize().padding(paddingValues).padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            // Online Toggle
            item {
                Card(
                        Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors =
                                CardDefaults.cardColors(
                                        containerColor =
                                                if (state.isOnline) SuccessGreen
                                                else MaterialTheme.colorScheme.surfaceVariant
                                )
                ) {
                    Row(
                            Modifier.fillMaxWidth().padding(20.dp),
                            verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                                if (state.isOnline) Icons.Default.Wifi else Icons.Default.WifiOff,
                                null,
                                tint =
                                        if (state.isOnline) OnPrimaryLight
                                        else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(32.dp)
                        )
                        Spacer(Modifier.width(16.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                    if (state.isOnline) "أنت متصل" else "أنت غير متصل",
                                    style = MaterialTheme.typography.titleLarge,
                                    color =
                                            if (state.isOnline) OnPrimaryLight
                                            else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                    if (state.isOnline) "ستصلك الطلبات الجديدة"
                                    else "لن تصلك أي طلبات",
                                    style = MaterialTheme.typography.bodySmall,
                                    color =
                                            if (state.isOnline) OnPrimaryLight.copy(alpha = 0.8f)
                                            else
                                                    MaterialTheme.colorScheme.onSurfaceVariant.copy(
                                                            alpha = 0.6f
                                                    )
                            )
                        }
                        if (state.isTogglingOnline) {
                            CircularProgressIndicator(
                                    Modifier.size(24.dp),
                                    color = OnPrimaryLight,
                                    strokeWidth = 2.dp
                            )
                        } else {
                            Switch(
                                    checked = state.isOnline,
                                    onCheckedChange = { viewModel.toggleOnline(context) },
                                    colors =
                                            SwitchDefaults.colors(
                                                    checkedThumbColor = OnPrimaryLight,
                                                    checkedTrackColor =
                                                            OnPrimaryLight.copy(alpha = 0.3f)
                                            )
                            )
                        }
                    }
                }
            }

            // Stats
            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    StatCard(
                            Icons.Default.ShoppingCart,
                            "الطلبات المكتملة",
                            "${state.vendor?.completedOrders ?: 0}",
                            WaterBlue,
                            Modifier.weight(1f)
                    )
                    StatCard(
                            Icons.Default.Star,
                            "متوسط التقييم",
                            "${state.vendor?.averageRating ?: 0.0}",
                            StarYellow,
                            Modifier.weight(1f)
                    )
                }
            }

            // Active Orders
            if (state.activeOrders.isNotEmpty()) {
                item {
                    Text(
                            "الطلبات الجارية",
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.padding(top = 8.dp)
                    )
                }
                items(state.activeOrders, key = { it.id }) { order ->
                    ActiveOrderCard(
                            order = order,
                            onUpdateStatus = { status ->
                                viewModel.updateOrderStatus(order.id, status)
                            },
                            onCancelOrder = { viewModel.vendorCancelOrder(order.id) }
                    )
                }
            }

            // Pending Orders
            item {
                Text(
                        "الطلبات المعلقة (${state.pendingOrders.size})",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(top = 8.dp)
                )
            }

            if (state.pendingOrders.isEmpty()) {
                item {
                    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
                        Column(
                                Modifier.fillMaxWidth().padding(32.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                    Icons.Default.Inbox,
                                    null,
                                    Modifier.size(48.dp),
                                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                    "لا توجد طلبات حالياً",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                            )
                        }
                    }
                }
            }

            items(state.pendingOrders, key = { it.id }) { order ->
                PendingOrderCard(
                        order = order,
                        isAccepting = state.acceptingOrderId == order.id,
                        onAccept = { viewModel.acceptOrder(order.id) }
                )
            }
        }
    }
}

@Composable
private fun StatCard(
        icon: androidx.compose.ui.graphics.vector.ImageVector,
        label: String,
        value: String,
        color: androidx.compose.ui.graphics.Color,
        modifier: Modifier = Modifier
) {
    Card(modifier, shape = RoundedCornerShape(16.dp)) {
        Column(
                Modifier.fillMaxWidth().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, null, tint = color, modifier = Modifier.size(28.dp))
            Spacer(Modifier.height(8.dp))
            Text(value, style = MaterialTheme.typography.headlineMedium, color = color)
            Text(
                    label,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun ActiveOrderCard(
        order: Order,
        onUpdateStatus: (String) -> Unit,
        onCancelOrder: () -> Unit
) {
    Card(
            Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            colors = CardDefaults.cardColors(containerColor = WaterBlue.copy(alpha = 0.05f))
    ) {
        Column(Modifier.fillMaxWidth().padding(16.dp)) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Person, null, tint = WaterBlue)
                Spacer(Modifier.width(8.dp))
                Text(
                        order.customerName ?: "زبون",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.weight(1f)
                )
                Card(
                        shape = RoundedCornerShape(8.dp),
                        colors =
                                CardDefaults.cardColors(
                                        containerColor = WaterCyan.copy(alpha = 0.1f)
                                )
                ) {
                    val statusLabel =
                            when (order.status) {
                                "ACCEPTED" -> "تم القبول"
                                "ON_THE_WAY" -> "في الطريق"
                                "ARRIVED" -> "وصل"
                                else -> order.status
                            }
                    Text(
                            statusLabel,
                            Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = WaterCyan
                    )
                }
            }
            order.customerAddress?.let {
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                            Icons.Default.LocationOn,
                            null,
                            Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                            it,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            val nextStatus =
                    when (order.status) {
                        "ACCEPTED" -> "ON_THE_WAY" to "بدء التوصيل"
                        "ON_THE_WAY" -> "ARRIVED" to "وصلت قرب الزبون"
                        "ARRIVED" -> "DELIVERED" to "تم التسليم"
                        else -> null
                    }
            nextStatus?.let { (status, label) ->
                Button(
                        onClick = { onUpdateStatus(status) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors =
                                ButtonDefaults.buttonColors(
                                        containerColor =
                                                if (status == "DELIVERED") SuccessGreen
                                                else WaterBlue
                                )
                ) { Text(label) }
            }
            // Vendor cancel button
            if (order.status == "ACCEPTED" || order.status == "ON_THE_WAY") {
                Spacer(Modifier.height(8.dp))
                OutlinedButton(
                        onClick = onCancelOrder,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = ErrorRed)
                ) { Text("إلغاء الطلب") }
            }
        }
    }
}

@Composable
private fun PendingOrderCard(order: Order, isAccepting: Boolean, onAccept: () -> Unit) {
    Card(
            Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(Modifier.fillMaxWidth().padding(16.dp)) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Person, null, tint = WaterBlue)
                Spacer(Modifier.width(8.dp))
                Text(
                        order.customerName ?: "زبون",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.weight(1f)
                )
                Card(
                        shape = RoundedCornerShape(8.dp),
                        colors =
                                CardDefaults.cardColors(
                                        containerColor = WaterBlue.copy(alpha = 0.1f)
                                )
                ) {
                    Text(
                            "${order.quantity ?: 0} غالون",
                            Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelMedium,
                            color = WaterBlue
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            order.customerAddress?.let {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                            Icons.Default.LocationOn,
                            null,
                            Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                            it,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }
            order.notes?.let {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                            Icons.Default.Notes,
                            null,
                            Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                            it,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            Button(
                    onClick = onAccept,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                    enabled = !isAccepting
            ) {
                if (isAccepting) {
                    CircularProgressIndicator(
                            Modifier.size(20.dp),
                            color = OnPrimaryLight,
                            strokeWidth = 2.dp
                    )
                } else {
                    Icon(Icons.Default.Check, null)
                    Spacer(Modifier.width(8.dp))
                    Text("قبول الطلب")
                }
            }
        }
    }
}
