package com.travenor.customer.presentation.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import com.travenor.customer.presentation.screens.auth.OnboardingScreen
import com.travenor.customer.presentation.screens.auth.SignInScreen
import com.travenor.customer.presentation.screens.home.BookingsScreen
import com.travenor.customer.presentation.screens.home.DetailsScreen
import com.travenor.customer.presentation.screens.home.HomeScreen
import com.travenor.customer.presentation.screens.home.SearchScreen
import com.travenor.customer.presentation.viewmodels.AuthViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun TravenorNavGraph(
    navController: NavHostController
) {
    val authViewModel: AuthViewModel = koinViewModel()
    val isAuthenticated by authViewModel.isAuthenticated.collectAsState()
    val isAuthStateInitialized by authViewModel.isAuthStateInitialized.collectAsState()

    // Reactive State Handling
    if (!isAuthStateInitialized) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            androidx.compose.material3.CircularProgressIndicator()
        }
    } else {
        val currentBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = currentBackStackEntry?.destination?.route

        // Bottom Navigation Logic
        val items = listOf(
            BottomNavigationItem("Home", Icons.Default.Home, ScreenRoutes.Home),
            BottomNavigationItem("Search", Icons.Default.Search, ScreenRoutes.Search),
            BottomNavigationItem("Bookings", Icons.Default.ShoppingCart, ScreenRoutes.Bookings),
            BottomNavigationItem("Profile", Icons.Default.Person, ScreenRoutes.Profile)
        )

        val showBottomBar = currentRoute?.contains("Home") == true || 
                            currentRoute?.contains("Search") == true ||
                            currentRoute?.contains("Bookings") == true ||
                            currentRoute?.contains("Profile") == true

        Scaffold(
            bottomBar = {
                if (showBottomBar) {
                    NavigationBar {
                        items.forEach { item ->
                            val isSelected = currentRoute?.contains(item.route::class.simpleName ?: "") == true
                            NavigationBarItem(
                                selected = isSelected,
                                onClick = {
                                    navController.navigate(item.route) {
                                        popUpTo(SubNavigation.HomeNavGraph) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = { Icon(item.icon, contentDescription = item.title) },
                                label = { Text(item.title) }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            // Determine Start Destination dynamically
            // Note: Changing startDestination triggers a recomposition of NavHost.
            // This is efficient enough for Auth state changes (only happens on login/logout).
            val startDest = if (isAuthenticated) SubNavigation.HomeNavGraph else SubNavigation.AuthNavGraph

            NavHost(
                navController = navController,
                startDestination = startDest,
                modifier = Modifier.padding(innerPadding)
            ) {
                // AUTH GRAPH
                navigation<SubNavigation.AuthNavGraph>(startDestination = ScreenRoutes.Onboarding) {
                    composable<ScreenRoutes.Onboarding> {
                        OnboardingScreen(navController = navController)
                    }
                    composable<ScreenRoutes.SignIn> {
                        SignInScreen(navController = navController, viewModel = authViewModel)
                    }
                    composable<ScreenRoutes.SignUp> {
                        com.travenor.customer.presentation.screens.auth.SignUpScreen(navController = navController, viewModel = authViewModel)
                    }
                }

                // HOME GRAPH
                navigation<SubNavigation.HomeNavGraph>(startDestination = ScreenRoutes.Home) {
                    composable<ScreenRoutes.Home> {
                        HomeScreen(navController)
                    }
                    composable<ScreenRoutes.Search> {
                         SearchScreen(navController)
                    }
                    composable<ScreenRoutes.Bookings> {
                         BookingsScreen(navController)
                    }
                    composable<ScreenRoutes.Profile> {
                         com.travenor.customer.presentation.screens.profile.ProfileScreen(navController)
                    }
                    composable<ScreenRoutes.Details> { backStackEntry ->
                        DetailsScreen(navController)
                    }
                }
            }
        }
    }
}

data class BottomNavigationItem(val title: String, val icon: ImageVector, val route: Any)
