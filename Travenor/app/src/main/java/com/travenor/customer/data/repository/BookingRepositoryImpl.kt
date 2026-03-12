package com.travenor.customer.data.repository

import com.travenor.customer.data.remote.FirebaseManager
import com.travenor.customer.domain.model.BookingRequest
import com.travenor.customer.data.MockData
import com.travenor.customer.domain.model.RequestStatus
import com.travenor.customer.domain.repository.BookingRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.QuerySnapshot
import com.google.firebase.firestore.DocumentSnapshot
import kotlinx.coroutines.tasks.await

class BookingRepositoryImpl(
   private val firebaseManager: FirebaseManager
) : BookingRepository {

    override fun sendBookingRequest(customerId: String, destinationId: String): Flow<String> = flow {
         val newRef = firebaseManager.firestore.collection("bookingRequests").document()
         val request = BookingRequest(
             id = newRef.id,
             customerId = customerId,
             destinationId = destinationId,
             status = RequestStatus.PENDING,
             createdAt = System.currentTimeMillis()
         )
         newRef.set(request).await()
         emit(newRef.id)
    }

    override fun getBookings(customerId: String): Flow<List<BookingRequest>> = callbackFlow {
        val listener = firebaseManager.firestore.collection("bookingRequests")
            .whereEqualTo("customerId", customerId)
            .addSnapshotListener { snapshot: QuerySnapshot?, error: FirebaseFirestoreException? ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    val bookings = snapshot.toObjects(BookingRequest::class.java)
                    if (bookings.isEmpty()) {
                        trySend(MockData.getBookings(customerId))
                    } else {
                        trySend(bookings)
                    }
                }
            }
        awaitClose { listener.remove() }
    }

    override fun listenToBookingStatus(requestId: String): Flow<BookingRequest> = callbackFlow {
        val listener = firebaseManager.firestore.collection("bookingRequests").document(requestId)
            .addSnapshotListener { snapshot: DocumentSnapshot?, error: FirebaseFirestoreException? ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val request = snapshot?.toObject(BookingRequest::class.java)
                if (request != null) {
                    trySend(request)
                }
            }
        awaitClose { listener.remove() }
    }

    override fun acceptRequest(requestId: String): Flow<Result<String>> = flow {
         // Customer app typically doesn't accept, but interface might be shared or used for testing
         // Not implemented for Customer
         emit(Result.failure(Exception("Customer cannot accept requests")))
    }

    override fun rejectRequest(requestId: String): Flow<Result<String>> = flow {
         // Customer app typically doesn't reject
          emit(Result.failure(Exception("Customer cannot reject requests")))
    }
}
