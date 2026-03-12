package com.travenor.customer.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.travenor.customer.domain.model.Destination
import com.travenor.customer.domain.repository.DestinationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SearchViewModel(
    private val destinationRepository: DestinationRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _allDestinations = MutableStateFlow<List<Destination>>(emptyList())
    
    // Combine query and data to produce results
    val searchResults: StateFlow<List<Destination>> = combine(_searchQuery, _allDestinations) { query, list ->
        if (query.isBlank()) {
            list
        } else {
            list.filter { 
                it.name.contains(query, ignoreCase = true) || 
                it.city.contains(query, ignoreCase = true) ||
                it.location.contains(query, ignoreCase = true)
            }
        }
        // Ideally should convert to StateFlow, but for simplicity we can expose this Flow or convert using stateIn
    }.stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        // Fetch all initially to filter locally (as per Prompt 4 "Real-time filtering as user types")
        // In large apps we might search on backend, but Firestore contains/like queries are limited.
        // Local filtering is efficient for small datasets.
        viewModelScope.launch {
            destinationRepository.getDestinations().collect { list ->
                _allDestinations.value = list
            }
        }
    }

    fun onSearchQueryChanged(newQuery: String) {
        _searchQuery.value = newQuery
    }
}
