package com.travenor.customer.domain.model

data class Destination(
    val id: String = "",
    val name: String = "",
    val location: String = "",
    val city: String = "",
    val imageUrl: String = "",
    val rating: Double = 0.0,
    val reviewCount: Int = 0,
    val pricePerPerson: Double = 0.0,
    val description: String = "",
    val visitorCount: Int = 0,
    val category: String = ""
)
