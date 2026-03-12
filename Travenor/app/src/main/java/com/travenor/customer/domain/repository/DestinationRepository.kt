package com.travenor.customer.domain.repository

import com.travenor.customer.domain.model.Destination
import kotlinx.coroutines.flow.Flow

interface DestinationRepository {
    fun getDestinations(): Flow<List<Destination>>
    fun getDestination(id: String): Flow<Destination?>
}
