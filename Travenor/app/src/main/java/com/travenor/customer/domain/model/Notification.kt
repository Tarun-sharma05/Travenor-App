package com.travenor.customer.domain.model

data class Notification(
    val id: String = "",
    val title: String = "",
    val body: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val isRead: Boolean = false,
    val type: String = "general" // booking_update, promo, etc.
)
