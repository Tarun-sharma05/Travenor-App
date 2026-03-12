package com.travenor.customer.data.repository

import com.travenor.customer.data.MockData
import com.travenor.customer.data.remote.FirebaseManager
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class DataSeeder @Inject constructor(
    private val firebaseManager: FirebaseManager
) {
    suspend fun seedDestinations() {
        val batch = firebaseManager.firestore.batch()
        val collection = firebaseManager.firestore.collection("destinations")

        MockData.destinations.forEach { dest ->
            val docRef = collection.document(dest.id)
            batch.set(docRef, dest)
        }

        batch.commit().await()
    }
    
    suspend fun seedBookings(userId: String) {
        val batch = firebaseManager.firestore.batch()
        val collection = firebaseManager.firestore.collection("bookingRequests")
        
        MockData.getBookings(userId).forEach { booking ->
             val docRef = collection.document(booking.id)
             batch.set(docRef, booking)
        }
        
        batch.commit().await()
    }
}
