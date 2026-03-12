package com.travenor.customer.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.travenor.customer.domain.model.Destination
import com.travenor.customer.domain.repository.DestinationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class HomeViewModel(
    private val destinationRepository: DestinationRepository
) : ViewModel() {

    // Store all data
    private val _allDestinations = MutableStateFlow<List<Destination>>(emptyList())
    
    // Category State
    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory

    // Filtered Output
    private val _destinations = MutableStateFlow<List<Destination>>(emptyList())
    val destinations: StateFlow<List<Destination>> = _destinations

    init {
        fetchDestinations()
        observeFiltering()
    }

    private fun observeFiltering() {
        viewModelScope.launch {
            kotlinx.coroutines.flow.combine(_allDestinations, _selectedCategory) { list, category ->
                if (category == "All") {
                    list
                } else {
                    list.filter { it.category.equals(category, ignoreCase = true) }
                }
            }.collectLatest { filteredList ->
                _destinations.value = filteredList
            }
        }
    }

    fun onCategorySelected(category: String) {
        _selectedCategory.value = category
    }

    private fun fetchDestinations() {
        viewModelScope.launch {
            destinationRepository.getDestinations().collectLatest { list ->
                _allDestinations.value = list
            }
        }
    }
}
