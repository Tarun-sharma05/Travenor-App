package com.travenor.customer.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.travenor.customer.domain.model.User
import com.travenor.customer.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

import com.travenor.customer.data.repository.DataSeeder

class ProfileViewModel(
    private val authRepository: AuthRepository,
    private val dataSeeder: DataSeeder
) : ViewModel() {

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user

    init {
        viewModelScope.launch {
            authRepository.getCurrentUser().collect { 
                _user.value = it
            }
        }
    }

    fun seedData() {
        viewModelScope.launch {
            dataSeeder.seedDestinations()
            val userId = _user.value?.id ?: "user_1"
            dataSeeder.seedBookings(userId)
        }
    }

    fun signOut() {
        viewModelScope.launch {
            authRepository.signOut()
            // Navigation handled by observing Auth state in Main/NavGraph
        }
    }
}
