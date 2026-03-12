package com.travenor.admin.data.repository

import com.travenor.admin.data.remote.FirebaseManager
import com.travenor.admin.domain.model.Destination
import com.travenor.admin.domain.repository.AdminDestinationRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AdminDestinationRepositoryImpl(
    private val firebaseManager: FirebaseManager
) : AdminDestinationRepository {

    override fun getMyDestinations(ownerId: String): Flow<List<Destination>> = callbackFlow {
        // In real app, query by ownerId
        // val query = firebaseManager.db.collection("destinations").whereEqualTo("ownerId", ownerId)
        // For simplicity/demo: get all
        val listener = firebaseManager.db.collection("destinations")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val destinations = snapshot?.toObjects(Destination::class.java) ?: emptyList()
                trySend(destinations)
            }
        awaitClose { listener.remove() }
    }

    override fun addDestination(destination: Destination): Flow<Result<String>> = flow {
        try {
            val ref = firebaseManager.db.collection("destinations").document()
            val newDest = destination.copy(id = ref.id) // Ensure ID is set
            ref.set(newDest).await()
            emit(Result.success(ref.id))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    override fun getDestination(id: String): Flow<Destination?> = callbackFlow {
        val listener = firebaseManager.db.collection("destinations").document(id)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                trySend(snapshot?.toObject(Destination::class.java))
            }
        awaitClose { listener.remove() }
    }
}
