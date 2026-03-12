package com.travenor.admin.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.travenor.admin.presentation.screens.DashboardScreen
import com.travenor.admin.presentation.screens.AddDestinationScreen
import com.travenor.admin.presentation.screens.BookingRequestsScreen

@Composable
fun AdminNavGraph(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = AdminRoutes.Dashboard
    ) {
        composable<AdminRoutes.Dashboard> {
            DashboardScreen(navController)
        }
        composable<AdminRoutes.AddDestination> {
            AddDestinationScreen(navController)
        }
        composable<AdminRoutes.BookingRequests> {
            BookingRequestsScreen(navController)
        }
        // Details if needed
    }
}
