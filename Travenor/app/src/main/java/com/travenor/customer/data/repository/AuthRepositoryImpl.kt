package com.travenor.customer.data.repository

import com.travenor.customer.data.remote.FirebaseManager
import com.travenor.customer.domain.model.User
import com.travenor.customer.domain.repository.AuthRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AuthRepositoryImpl(
    private val firebaseManager: FirebaseManager
) : AuthRepository {

    override fun signIn(email: String, password: String): Flow<Result<Unit>> = flow {
        try {
            firebaseManager.auth.signInWithEmailAndPassword(email, password).await()
            emit(Result.success(Unit))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    override fun signUp(email: String, password: String, name: String): Flow<Result<Unit>> = flow {
        try {
            val result = firebaseManager.auth.createUserWithEmailAndPassword(email, password).await()
            val user = result.user
            if (user != null) {
                val profileUpdates = com.google.firebase.auth.userProfileChangeRequest {
                    displayName = name
                }
                user.updateProfile(profileUpdates).await()
                emit(Result.success(Unit))
            } else {
                emit(Result.failure(Exception("Sign up failed")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    override fun getCurrentUser(): Flow<User?> = callbackFlow {
        val listener = com.google.firebase.auth.FirebaseAuth.AuthStateListener { auth ->
            val firebaseUser = auth.currentUser
            if (firebaseUser != null) {
                // In a real app, fetch User from Firestore("users").doc(uid)
                // For now, mapping firebaseUser directly
                val user = User(
                    id = firebaseUser.uid,
                    name = firebaseUser.displayName ?: "Travenor User",
                    email = firebaseUser.email ?: "user@travenor.com",
                    avatar = firebaseUser.photoUrl?.toString() ?: ""
                )
                trySend(user)
            } else {
                trySend(null)
            }
        }
        firebaseManager.auth.addAuthStateListener(listener)
        trySend(null) // Emit initial state logic if needed, or wait for listener
        awaitClose { firebaseManager.auth.removeAuthStateListener(listener) }
    }

    override suspend fun signOut() {
        firebaseManager.auth.signOut()
    }
}
