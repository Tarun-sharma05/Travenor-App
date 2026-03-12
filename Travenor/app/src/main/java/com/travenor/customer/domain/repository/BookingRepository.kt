package com.travenor.customer.domain.repository

import com.travenor.customer.domain.model.BookingRequest
import kotlinx.coroutines.flow.Flow

interface BookingRepository {
    fun sendBookingRequest(customerId: String, destinationId: String): Flow<String> // returns requestId
    fun getBookings(customerId: String): Flow<List<BookingRequest>>
    fun listenToBookingStatus(requestId: String): Flow<BookingRequest>
    fun acceptRequest(requestId: String): Flow<Result<String>>
    fun rejectRequest(requestId: String): Flow<Result<String>>
}
