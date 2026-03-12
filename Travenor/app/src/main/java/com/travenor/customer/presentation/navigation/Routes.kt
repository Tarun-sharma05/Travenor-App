package com.travenor.customer.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class ScreenRoutes {
    // Auth Screens

    @Serializable
    data object Onboarding : ScreenRoutes()

    @Serializable
    data object SignIn : ScreenRoutes()

    @Serializable
    data object SignUp : ScreenRoutes()

    // Main App (Home Graph) Screens
    @Serializable
    data object Home : ScreenRoutes()

    @Serializable
    data object Search : ScreenRoutes()

    @Serializable
    data object Bookings : ScreenRoutes()

    @Serializable
    data object Profile : ScreenRoutes()

    @Serializable
    data object Notifications : ScreenRoutes()

    // Details Screen with argument
    @Serializable
    data class Details(val destinationId: String) : ScreenRoutes()
}

@Serializable
sealed class SubNavigation {
    @Serializable
    data object AuthNavGraph : SubNavigation()

    @Serializable
    data object HomeNavGraph : SubNavigation()
}
