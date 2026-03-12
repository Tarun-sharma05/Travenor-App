package com.travenor.admin.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.travenor.admin.domain.model.BookingRequest
import com.travenor.admin.domain.model.RequestStatus
import com.travenor.admin.domain.repository.AdminBookingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

class BookingRequestsViewModel(
    private val repository: AdminBookingRepository
) : ViewModel() {
    private val _requests = MutableStateFlow<List<BookingRequest>>(emptyList())
    val requests: StateFlow<List<BookingRequest>> = _requests

    init {
        viewModelScope.launch {
            repository.getBookingRequests("owner_1").collect { 
                 _requests.value = it
            }
        }
    }

    fun accept(id: String) {
        viewModelScope.launch { repository.acceptRequest(id) }
    }
    
    fun reject(id: String) {
        viewModelScope.launch { repository.rejectRequest(id) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingRequestsScreen(
    navController: NavController,
    viewModel: BookingRequestsViewModel = koinViewModel()
) {
    val requests by viewModel.requests.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Booking Requests") }) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            items(requests) { request ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Request from ${request.customerName}", fontWeight = FontWeight.Bold)
                        Text(text = "Status: ${request.status}")
                        
                        if (request.status == RequestStatus.PENDING) {
                            Row(modifier = Modifier.padding(top = 8.dp)) {
                                Button(
                                    onClick = { viewModel.accept(request.id) },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF34A853))
                                ) { Text("Accept") }
                                Spacer(modifier = Modifier.width(8.dp))
                                Button(
                                    onClick = { viewModel.reject(request.id) },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                                ) { Text("Reject") }
                            }
                        }
                    }
                }
            }
        }
    }
}
