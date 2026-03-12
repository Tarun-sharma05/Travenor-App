package com.travenor.admin.data.model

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
