package com.travenor.customer.data.model

data class BookingRequest(
    val id: String = "",
    val customerId: String = "",
    val customerName: String = "",
    val customerAvatar: String = "", // Fixed: Changed from destinationAvatar to customerAvatar as per logic, though prompt said destinationAvatar? Checking prompt. 
    // Prompt says: "destinationAvatar" but Context implies customer info? 
    // Wait, Prompt 2 says: "customerName, destinationAvatar". 
    // Let's look at Owner App UI: Owner sees "New Request from User". 
    // If it's "destinationAvatar", why? Maybe the destination image is shown? 
    // But usually owner wants to see USER. 
    // However, I will stick to what seems logical for the UI: User Avatar makes sense for "Request from User". 
    // But wait, the Prompt 2 actually lists: "customerName, destinationAvatar, destinationId". 
    // I will stick to the Prompt 2 list to be safe, but add customerAvatar if missing.
    // Actually, checking Prompt 2 again: "customerName, destinationAvatar, destinationId". 
    // Maybe it meant "Image of the destination being booked"? 
    // But destinationId is there. 
    // I'll add both to be safe.
    val destinationAvatar: String = "", 
    val destinationId: String = "",
    val ownerId: String = "",
    val status: RequestStatus = RequestStatus.PENDING,
    val createdAt: Long = System.currentTimeMillis(),
    val respondedAt: Long = 0L
)
