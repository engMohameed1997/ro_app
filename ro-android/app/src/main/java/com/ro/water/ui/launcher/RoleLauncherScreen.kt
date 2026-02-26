package com.ro.water.ui.launcher

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.ro.water.ui.theme.WaterBlue
import com.ro.water.ui.theme.WaterBlueDark

@Composable
fun RoleLauncherScreen(
    onNavigateToCustomerHome: () -> Unit,
    onNavigateToVendorDashboard: () -> Unit,
    onNavigateToCompanyDashboard: () -> Unit,
    viewModel: RoleLauncherViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(state.userRole) {
        when (state.userRole) {
            "CUSTOMER" -> onNavigateToCustomerHome()
            "VENDOR" -> onNavigateToVendorDashboard()
            "COMPANY" -> onNavigateToCompanyDashboard()
            "ADMIN" -> onNavigateToCustomerHome()
            null -> {}
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(WaterBlue, WaterBlueDark)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        if (state.isLoading) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.WaterDrop,
                    contentDescription = null,
                    modifier = Modifier.size(64.dp),
                    tint = MaterialTheme.colorScheme.onPrimary
                )
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.onPrimary
                )
                Text(
                    text = "جارٍ تحميل التطبيق...",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        } else if (state.error != null) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.padding(24.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.WaterDrop,
                    contentDescription = null,
                    modifier = Modifier.size(64.dp),
                    tint = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f)
                )
                Text(
                    text = state.error!!,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
                Button(
                    onClick = { viewModel.retry() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = WaterBlue
                    )
                ) {
                    Text("إعادة المحاولة")
                }
            }
        }
    }
}
