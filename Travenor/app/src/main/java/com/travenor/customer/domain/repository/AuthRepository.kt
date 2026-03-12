package com.travenor.customer.domain.repository

import com.travenor.customer.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun signIn(email: String, password: String): Flow<Result<Unit>>
    fun signUp(email: String, password: String, name: String): Flow<Result<Unit>>
    fun getCurrentUser(): Flow<User?>
    suspend fun signOut()
}
