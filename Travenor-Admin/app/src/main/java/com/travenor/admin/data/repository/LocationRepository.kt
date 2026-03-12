package com.travenor.admin.data.repository

import com.travenor.admin.data.model.Location
import com.travenor.admin.data.remote.FirebaseManager
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await

class LocationRepository {
    private val firestore = FirebaseManager.db
    private val collection = firestore.collection("locations") // Or "destinations" if shared logic?
    // Prompt 2 says: "getAvailableLocations".
    // "Location.kt - for owner app: id, name, city, imageUrl"
    // We'll trust "destinations" collection holds these if it's the same data as Customer app sees.
    // But Prompt 2 also listed "locations" in "getAvailableLocations" context.
    // Let's assume there is a fixed list of locations Owner can manage.
    // For now, I'll allow reading from "destinations" as they seem to map 1:1.
    // Wait, Prompt 8 says "Add 2 destinations...".
    // So "destinations" is the collection.
    
    fun getAvailableLocations(): Flow<List<Location>> = callbackFlow {
        // Listening to destinations so owner can pick one to "Own" / Be active for
        val listener = firestore.collection("destinations").addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }
            if (snapshot != null) {
                val locations = snapshot.toObjects(Location::class.java)
                trySend(locations)
            }
        }
        awaitClose { listener.remove() }
    }

    fun markLocationActive(ownerId: String, locationId: String): Flow<Result<Boolean>> = flow {
        try {
            // Update owner's active location in "owners" collection
            val ownerData = mapOf("activeLocation" to locationId)
            firestore.collection("owners").document(ownerId).set(ownerData).await()
            emit(Result.success(true))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}
