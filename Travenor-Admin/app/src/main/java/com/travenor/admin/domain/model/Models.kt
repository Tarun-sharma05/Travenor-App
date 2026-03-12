package com.travenor.admin.domain.model

data class Destination(
    val id: String = "",
    val name: String = "",
    val location: String = "",
    val city: String = "",
    val imageUrl: String = "",
    val rating: Float = 0f,
    val reviewCount: Int = 0,
    val pricePerPerson: Double = 0.0,
    val description: String = "",
    val visitorCount: Int = 0,
    val ownerId: String = "" // Important for Admin
)

data class BookingRequest(
    val id: String = "",
    val customerId: String = "",
    val customerName: String = "",
    val customerAvatar: String = "",
    val destinationAvatar: String = "",
    val destinationId: String = "",
    val ownerId: String = "",
    val status: RequestStatus = RequestStatus.PENDING,
    val createdAt: Long = System.currentTimeMillis(),
    val respondedAt: Long = 0L
)

enum class RequestStatus {
    PENDING,
    ACCEPTED,
    REJECTED
}
