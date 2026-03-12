package com.travenor.admin.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class AdminRoutes {
    @Serializable
    data object Dashboard : AdminRoutes()

    @Serializable
    data object AddDestination : AdminRoutes()

    @Serializable
    data object BookingRequests : AdminRoutes()

    @Serializable
    data class DestinationDetails(val id: String) : AdminRoutes()
}
