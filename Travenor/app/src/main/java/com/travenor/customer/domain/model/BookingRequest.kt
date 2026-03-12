package com.travenor.customer.domain.model

data class BookingRequest(
    val id: String = "",
    val customerId: String = "",
    val customerName: String = "",
    val customerAvatar: String = "",
    val destinationAvatar: String = "",
    val destinationId: String = "",
    val destinationName: String = "",
    val destinationLocation: String = "",
    val price: Double = 0.0,
    val ownerId: String = "",
    val status: RequestStatus = com.travenor.customer.domain.model.RequestStatus.PENDING,
    val createdAt: Long = System.currentTimeMillis(),
    val respondedAt: Long = 0L
)
