package com.travenor.admin.data.repository

import com.travenor.admin.data.remote.FirebaseManager
import com.travenor.admin.domain.model.BookingRequest
import com.travenor.admin.domain.model.RequestStatus
import com.travenor.admin.domain.repository.AdminBookingRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AdminBookingRepositoryImpl(
    private val firebaseManager: FirebaseManager
) : AdminBookingRepository {

    override fun getBookingRequests(ownerId: String): Flow<List<BookingRequest>> = callbackFlow {
        // In real app, query by ownerId
        val listener = firebaseManager.db.collection("bookingRequests")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val requests = snapshot?.toObjects(BookingRequest::class.java) ?: emptyList()
                trySend(requests)
            }
        awaitClose { listener.remove() }
    }

    override fun acceptRequest(requestId: String): Flow<Result<String>> = flow {
        try {
            firebaseManager.db.collection("bookingRequests").document(requestId)
                .update("status", RequestStatus.ACCEPTED)
                .await()
            emit(Result.success("Accepted"))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    override fun rejectRequest(requestId: String): Flow<Result<String>> = flow {
         try {
            firebaseManager.db.collection("bookingRequests").document(requestId)
                .update("status", RequestStatus.REJECTED)
                .await()
            emit(Result.success("Rejected"))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}
