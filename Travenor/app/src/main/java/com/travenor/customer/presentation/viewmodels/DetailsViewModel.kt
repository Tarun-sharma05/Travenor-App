package com.travenor.customer.presentation.viewmodels

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.travenor.customer.domain.model.BookingRequest
import com.travenor.customer.domain.model.Destination
import com.travenor.customer.domain.model.RequestStatus
import com.travenor.customer.domain.repository.BookingRepository
import com.travenor.customer.domain.repository.DestinationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetailsViewModel(
    private val destinationRepository: DestinationRepository,
    private val bookingRepository: BookingRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    // Argument from navigation
    private val destinationId: String = checkNotNull(savedStateHandle["destinationId"])

    private val _destination = MutableStateFlow<Destination?>(null)
    val destination: StateFlow<Destination?> = _destination

    private val _bookingStatus = MutableStateFlow<BookingStatus>(BookingStatus.Idle)
    val bookingStatus: StateFlow<BookingStatus> = _bookingStatus

    sealed class BookingStatus {
        object Idle : BookingStatus()
        object Requesting : BookingStatus()
        object Accepted : BookingStatus()
        object Rejected : BookingStatus()
    }

    init {
        fetchDestination()
    }

    private fun fetchDestination() {
        viewModelScope.launch {
            destinationRepository.getDestination(destinationId).collect {
                _destination.value = it
            }
        }
    }

    fun sendBookingRequest() {
        val dest = _destination.value ?: return
        
        _bookingStatus.value = BookingStatus.Requesting
        
        viewModelScope.launch {
            // Mock Customer ID for now (Prompt 8 handles real auth)
            // Or get from AuthRepository if injected.
            val customerId = "mock_customer_id" 
            
            bookingRepository.sendBookingRequest(customerId, destinationId).collect { requestId ->
                // Start listening to the status
                listenToStatus(requestId)
            }
        }
    }

    private fun listenToStatus(requestId: String) {
        viewModelScope.launch {
            bookingRepository.listenToBookingStatus(requestId).collect { request ->
                _bookingStatus.value = when (request.status) {
                    RequestStatus.PENDING -> BookingStatus.Requesting
                    RequestStatus.ACCEPTED -> BookingStatus.Accepted
                    RequestStatus.REJECTED -> BookingStatus.Rejected
                }
            }
        }
    }
}
