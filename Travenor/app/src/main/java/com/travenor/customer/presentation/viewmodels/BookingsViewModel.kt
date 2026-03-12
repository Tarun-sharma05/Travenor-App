package com.travenor.customer.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.travenor.customer.domain.model.BookingRequest
import com.travenor.customer.domain.repository.BookingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class BookingsViewModel(
    private val bookingRepository: BookingRepository,
    private val authRepository: com.travenor.customer.domain.repository.AuthRepository
) : ViewModel() {

    private val _bookings = MutableStateFlow<List<BookingRequest>>(emptyList())
    val bookings: StateFlow<List<BookingRequest>> = _bookings

    init {
        viewModelScope.launch {
            authRepository.getCurrentUser().collect { user ->
                if (user != null) {
                    bookingRepository.getBookings(user.id).collect { 
                        _bookings.value = it
                    }
                } else {
                    // Handle unauthenticated state or default to empty/mock
                     bookingRepository.getBookings("user_1").collect { 
                        _bookings.value = it
                    }
                }
            }
        }
    }
}
