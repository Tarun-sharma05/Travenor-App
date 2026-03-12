package com.travenor.customer.data.repository

import com.travenor.customer.data.remote.FirebaseManager
import com.travenor.customer.domain.model.Notification
import com.travenor.customer.domain.repository.NotificationRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.QuerySnapshot

class NotificationRepositoryImpl(
    private val firebaseManager: FirebaseManager
) : NotificationRepository {

    override fun getNotifications(userId: String): Flow<List<Notification>> = callbackFlow {
        // In real app, query by userId or topic.
        // For now, if empty, return mock.
        val listener = firebaseManager.firestore.collection("notifications")
             .whereEqualTo("userId", userId)
             .addSnapshotListener { snapshot: QuerySnapshot?, error: FirebaseFirestoreException? ->
                 if (error != null) {
                     close(error)
                     return@addSnapshotListener
                 }
                 if (snapshot != null) {
                     val notifications = snapshot.toObjects(Notification::class.java)
                     if (notifications.isEmpty()) {
                         trySend(getMockNotifications())
                     } else {
                         trySend(notifications)
                     }
                 }
             }
         awaitClose { listener.remove() }
    }

    override suspend fun markAsRead(notificationId: String) {
        // TODO: Implement Firestore update
    }

    private fun getMockNotifications(): List<Notification> {
        return listOf(
             Notification(
                 id = "1",
                 title = "Welcome to Travenor!",
                 body = "Start planning your next adventure with us.",
                 timestamp = System.currentTimeMillis() - 86400000
             ),
             Notification(
                 id = "2",
                 title = "Booking Confirmed",
                 body = "Your trip to Bali has been confirmed.",
                 timestamp = System.currentTimeMillis() - 172800000
             ),
             Notification(
                 id = "3",
                 title = "New Destination Alert",
                 body = "Check out our new locations in Switzerland.",
                 timestamp = System.currentTimeMillis() - 259200000
             )
        )
    }
}
