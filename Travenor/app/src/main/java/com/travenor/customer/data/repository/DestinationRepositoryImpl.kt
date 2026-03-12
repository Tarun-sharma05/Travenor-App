package com.travenor.customer.data.repository

import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.QuerySnapshot
import com.travenor.customer.data.remote.FirebaseManager
import com.travenor.customer.domain.model.Destination
import com.travenor.customer.domain.repository.DestinationRepository
import com.travenor.customer.data.MockData
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class DestinationRepositoryImpl constructor(
    private val firebaseManager: FirebaseManager
) : DestinationRepository {

    override fun getDestinations(): Flow<List<Destination>> = callbackFlow {
        val listener = firebaseManager.firestore.collection("destinations")
            .addSnapshotListener { snapshot: QuerySnapshot?, error: FirebaseFirestoreException? ->
                if (error != null) {
                     close(error)
                     return@addSnapshotListener
                }
                if (snapshot != null) {
                    val destinations = snapshot.toObjects(Destination::class.java)
                    if (destinations.isEmpty()) {
                        trySend(MockData.destinations)
                    } else {
                        trySend(destinations)
                    }
                }
            }
        awaitClose { listener.remove() }
    }

    override fun getDestination(id: String): Flow<Destination?> = callbackFlow {
        val listener = firebaseManager.firestore.collection("destinations").document(id)
            .addSnapshotListener { snapshot: DocumentSnapshot?, error: FirebaseFirestoreException? ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null && snapshot.exists()) {
                    trySend(snapshot.toObject(Destination::class.java))
                } else {
                     // Check mock data
                     val mockDest = MockData.destinations.find { it.id == id }
                     trySend(mockDest)
                }
            }
        awaitClose { listener.remove() }
    }
}
