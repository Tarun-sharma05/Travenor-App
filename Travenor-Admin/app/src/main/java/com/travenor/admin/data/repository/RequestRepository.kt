package com.travenor.admin.data.repository

import com.travenor.admin.data.model.BookingRequest
import com.travenor.admin.data.model.RequestStatus
import com.travenor.admin.data.remote.FirebaseManager
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await

class RequestRepository {
    private val firestore = FirebaseManager.db
    private val collection = firestore.collection("bookingRequests")

    fun listenToRequests(locationId: String): Flow<List<BookingRequest>> = callbackFlow {
        // Listen for PENDING requests for the active location
        val query = collection
            .whereEqualTo("destinationId", locationId)
            .whereEqualTo("status", RequestStatus.PENDING) // Needs proper Enum mapping in Firestore or String.
            // Firestore stores Enums as Strings usually if using default serialization, or Enum constant name.
            // We'll rely on default enum serialization.

        val listener = query.addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }
            if (snapshot != null) {
                val requests = snapshot.toObjects(BookingRequest::class.java)
                trySend(requests)
            }
        }
        awaitClose { listener.remove() }
    }

    fun acceptRequest(requestId: String): Flow<Result<Boolean>> = flow {
        try {
            collection.document(requestId).update(
                mapOf(
                    "status" to RequestStatus.ACCEPTED,
                    "respondedAt" to System.currentTimeMillis()
                )
            ).await()
            emit(Result.success(true))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    fun rejectRequest(requestId: String): Flow<Result<Boolean>> = flow {
        try {
            collection.document(requestId).update(
                mapOf(
                    "status" to RequestStatus.REJECTED,
                    "respondedAt" to System.currentTimeMillis()
                )
            ).await()
            emit(Result.success(true))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}
