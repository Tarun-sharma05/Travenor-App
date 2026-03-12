package com.travenor.customer.data.model

data class Destination(
    val id: String = "",
    val name: String = "",
    val location: String = "",
    val city: String = "", // "Kolkata" or "Bombay"
    val imageUrl: String = "",
    val rating: Float = 0f,
    val reviewCount: Int = 0,
    val pricePerPerson: Double = 0.0,
    val description: String = "",
    val visitorCount: Int = 0
)
