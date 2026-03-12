package com.travenor.admin.domain.repository

import com.travenor.admin.domain.model.BookingRequest
import com.travenor.admin.domain.model.Destination
import kotlinx.coroutines.flow.Flow

interface AdminDestinationRepository {
    fun getMyDestinations(ownerId: String): Flow<List<Destination>>
    fun addDestination(destination: Destination): Flow<Result<String>>
    fun getDestination(id: String): Flow<Destination?>
}

interface AdminBookingRepository {
    fun getBookingRequests(ownerId: String): Flow<List<BookingRequest>>
    fun acceptRequest(requestId: String): Flow<Result<String>>
    fun rejectRequest(requestId: String): Flow<Result<String>>
}
