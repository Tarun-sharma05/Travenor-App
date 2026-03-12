package com.travenor.customer.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.travenor.customer.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password

    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name

    private val _uiState = MutableStateFlow<UiState>(UiState.Idle)
    val uiState: StateFlow<UiState> = _uiState

    // Reactive Auth State
    private val _isAuthenticated = MutableStateFlow(false)
    val isAuthenticated: StateFlow<Boolean> = _isAuthenticated

    private val _isAuthStateInitialized = MutableStateFlow(false)
    val isAuthStateInitialized: StateFlow<Boolean> = _isAuthStateInitialized

    init {
        checkAuthState()
    }

    private fun checkAuthState() {
         viewModelScope.launch {
             authRepository.getCurrentUser().collect { user ->
                 _isAuthenticated.value = user != null
                 _isAuthStateInitialized.value = true
             }
         }
    }

    sealed class UiState {
        object Idle : UiState()
        object Loading : UiState()
        data class Success(val message: String) : UiState()
        data class Error(val message: String) : UiState()
    }

    fun onEmailChanged(newEmail: String) {
        _email.value = newEmail
    }

    fun onPasswordChanged(newPassword: String) {
        _password.value = newPassword
    }

    fun onNameChanged(newName: String) {
        _name.value = newName
    }

    fun signIn() {
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            authRepository.signIn(_email.value, _password.value).collect { result ->
                if (result.isSuccess) {
                    _uiState.value = UiState.Success("Signed In")
                } else {
                    _uiState.value = UiState.Error(result.exceptionOrNull()?.message ?: "Unknown Error")
                }
            }
        }
    }

    fun signUp() {
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            authRepository.signUp(_email.value, _password.value, _name.value).collect { result ->
                if (result.isSuccess) {
                    _uiState.value = UiState.Success("Account Created")
                } else {
                    _uiState.value = UiState.Error(result.exceptionOrNull()?.message ?: "Sign up failed")
                }
            }
        }
    }
}
