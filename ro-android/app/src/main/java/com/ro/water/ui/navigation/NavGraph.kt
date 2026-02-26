package com.ro.water.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ro.water.ui.auth.AuthViewModel
import com.ro.water.ui.auth.OtpScreen
import com.ro.water.ui.auth.PhoneLoginScreen
import com.ro.water.ui.auth.RoleSelectionScreen
import com.ro.water.ui.home.HomeScreen
import com.ro.water.ui.launcher.RoleLauncherScreen
import com.ro.water.ui.map.MapScreen
import com.ro.water.ui.order.OrderTrackingScreen
import com.ro.water.ui.profile.ProfileScreen
import com.ro.water.ui.rating.RatingScreen
import com.ro.water.ui.vendor.VendorDashboardScreen

object Routes {
    const val PHONE_LOGIN = "phone_login"
    const val OTP = "otp/{phone}"
    const val ROLE_SELECTION = "role_selection"
    const val ROLE_LAUNCHER = "role_launcher"
    const val HOME = "home"
    const val MAP = "map/{orderType}"
    const val ORDER_TRACKING = "order_tracking/{orderId}"
    const val RATING = "rating/{orderId}"
    const val VENDOR_DASHBOARD = "vendor_dashboard"
    const val PROFILE = "profile"
}

@Composable
fun RoNavGraph() {
    val navController = rememberNavController()
    // Check if user is already logged in
    val firebaseUser = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser
    val startRoute = if (firebaseUser != null) Routes.ROLE_LAUNCHER else Routes.PHONE_LOGIN

    NavHost(navController = navController, startDestination = startRoute) {
        composable(Routes.PHONE_LOGIN) { backStackEntry ->
            // Scope AuthViewModel to this entry so OTP screen can share the same instance
            val authViewModel: AuthViewModel = hiltViewModel(backStackEntry)
            PhoneLoginScreen(
                    onNavigateToOtp = { phone -> navController.navigate("otp/$phone") },
                    viewModel = authViewModel
            )
        }

        composable(
                Routes.OTP,
                arguments = listOf(navArgument("phone") { type = NavType.StringType })
        ) { backStackEntry ->
            val phone = backStackEntry.arguments?.getString("phone") ?: ""
            // Get the SAME AuthViewModel from the PHONE_LOGIN back stack entry
            // This ensures verificationId is preserved across screens
            val phoneLoginEntry =
                    remember(backStackEntry) { navController.getBackStackEntry(Routes.PHONE_LOGIN) }
            val authViewModel: AuthViewModel = hiltViewModel(phoneLoginEntry)
            OtpScreen(
                    phone = phone,
                    onLoginSuccess = { isNewUser ->
                        if (isNewUser) {
                            navController.navigate(Routes.ROLE_SELECTION) {
                                popUpTo(Routes.PHONE_LOGIN) { inclusive = true }
                            }
                        } else {
                            navController.navigate(Routes.HOME) {
                                popUpTo(Routes.PHONE_LOGIN) { inclusive = true }
                            }
                        }
                    },
                    viewModel = authViewModel
            )
        }

        composable(Routes.ROLE_SELECTION) {
            RoleSelectionScreen(
                    onRoleSelected = { role ->
                        if (role == "VENDOR" || role == "COMPANY") {
                            navController.navigate(Routes.VENDOR_DASHBOARD) {
                                popUpTo(Routes.PHONE_LOGIN) { inclusive = true }
                            }
                        } else {
                            navController.navigate(Routes.HOME) {
                                popUpTo(Routes.PHONE_LOGIN) { inclusive = true }
                            }
                        }
                    }
            )
        }

        composable(Routes.ROLE_LAUNCHER) {
            RoleLauncherScreen(
                    onNavigateToCustomerHome = {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.ROLE_LAUNCHER) { inclusive = true }
                        }
                    },
                    onNavigateToVendorDashboard = {
                        navController.navigate(Routes.VENDOR_DASHBOARD) {
                            popUpTo(Routes.ROLE_LAUNCHER) { inclusive = true }
                        }
                    },
                    onNavigateToCompanyDashboard = {
                        navController.navigate(Routes.VENDOR_DASHBOARD) {
                            popUpTo(Routes.ROLE_LAUNCHER) { inclusive = true }
                        }
                    }
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                    onOrderFromVendor = { navController.navigate("map/MOBILE_VENDOR") },
                    onOrderFromCompany = { navController.navigate("map/COMPANY") },
                    onNavigateToVendorDashboard = {
                        navController.navigate(Routes.VENDOR_DASHBOARD)
                    },
                    onNavigateToProfile = { navController.navigate(Routes.PROFILE) }
            )
        }

        composable(
                Routes.MAP,
                arguments = listOf(navArgument("orderType") { type = NavType.StringType })
        ) { backStackEntry ->
            val orderType = backStackEntry.arguments?.getString("orderType") ?: "MOBILE_VENDOR"
            MapScreen(
                    orderType = orderType,
                    onOrderCreated = { orderId ->
                        navController.navigate("order_tracking/$orderId")
                    },
                    onBack = { navController.popBackStack() }
            )
        }

        composable(
                Routes.ORDER_TRACKING,
                arguments = listOf(navArgument("orderId") { type = NavType.LongType })
        ) { backStackEntry ->
            val orderId = backStackEntry.arguments?.getLong("orderId") ?: 0L
            OrderTrackingScreen(
                    orderId = orderId,
                    onOrderCompleted = { navController.navigate("rating/$orderId") },
                    onBack = { navController.popBackStack() }
            )
        }

        composable(
                Routes.RATING,
                arguments = listOf(navArgument("orderId") { type = NavType.LongType })
        ) { backStackEntry ->
            val orderId = backStackEntry.arguments?.getLong("orderId") ?: 0L
            RatingScreen(
                    orderId = orderId,
                    onDone = {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.HOME) { inclusive = true }
                        }
                    }
            )
        }

        composable(Routes.VENDOR_DASHBOARD) {
            VendorDashboardScreen(onBack = { navController.popBackStack() })
        }

        composable(Routes.PROFILE) {
            ProfileScreen(
                    onBack = { navController.popBackStack() },
                    onLogout = {
                        navController.navigate(Routes.PHONE_LOGIN) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
            )
        }
    }
}
