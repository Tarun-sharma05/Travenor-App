package com.travenor.customer.presentation.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.travenor.customer.presentation.components.CustomButton
import com.travenor.customer.presentation.components.ExpandableText
import com.travenor.customer.presentation.viewmodels.DetailsViewModel
import com.travenor.customer.ui.theme.Gray
import com.travenor.customer.ui.theme.PrimaryBlue
import com.travenor.customer.ui.theme.TextDark
import org.koin.androidx.compose.koinViewModel

@Composable
fun DetailsScreen(
    navController: NavController,
    viewModel: DetailsViewModel = koinViewModel()
) {
    val destination by viewModel.destination.collectAsState()
    val bookingStatus by viewModel.bookingStatus.collectAsState()

    val dest = destination

    if (dest != null) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Scrollable Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(androidx.compose.foundation.rememberScrollState())
                    .padding(bottom = 100.dp) // Space for sticky footer
            ) {
                // 1. Immersive Header Image
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp)
                ) {
                    AsyncImage(
                        model = dest.imageUrl,
                        contentDescription = dest.name,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)),
                        contentScale = ContentScale.Crop
                    )
                    
                    // Top Bar Actions
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 48.dp, start = 24.dp, end = 24.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { navController.popBackStack() },
                            modifier = Modifier
                                .size(44.dp)
                                .background(Color.White.copy(alpha = 0.9f), RoundedCornerShape(12.dp))
                        ) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = TextDark)
                        }
                        
                        IconButton(
                            onClick = { /* TODO: Bookmark */ },
                            modifier = Modifier
                                .size(44.dp)
                                .background(Color.White.copy(alpha = 0.9f), RoundedCornerShape(12.dp))
                        ) {
                            Icon(Icons.Default.FavoriteBorder, contentDescription = "Save", tint = TextDark)
                        }
                    }
                }

                // 2. Main Details
                Column(
                    modifier = Modifier.padding(24.dp)
                ) {
                    // Title & Location
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Start as Alignment.Vertical
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = dest.name,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextDark,
                                lineHeight = 34.sp
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.LocationOn, 
                                    contentDescription = null, 
                                    tint = PrimaryBlue, 
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${dest.location}, ${dest.city}",
                                    color = Gray,
                                    fontSize = 14.sp
                                )
                            }
                        }
                        
                        // Rating Card
                        /* 
                           Could be a small card or just the rating.
                           Let's use the Rating component from previous prompt if available, 
                           or build a simple polished one.
                        */
                        /* Reuse RatingBar or simple text */
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // 3. Info Cards Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        InfoCard(icon = Icons.Default.AccessTime, label = "Duration", value = "4 Days")
                        InfoCard(icon = Icons.Default.Star, label = "Rating", value = "${dest.rating}")
                        InfoCard(icon = Icons.Default.Cloud, label = "Weather", value = "24°C")
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // 4. Description
                    Text(
                        text = "Description",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    ExpandableText(text = dest.description)

                    Spacer(modifier = Modifier.height(24.dp))

                    // 5. Gallery
                    Text(
                        text = "Gallery",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(5) {
                            AsyncImage(
                                model = dest.imageUrl, // Mock carousel with same image
                                contentDescription = null,
                                modifier = Modifier
                                    .size(80.dp)
                                    .clip(RoundedCornerShape(16.dp)),
                                contentScale = ContentScale.Crop
                            )
                        }
                    }
                }
            }

            // 6. Sticky Bottom Footer
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(Color.White)
                    .drawBehind { // Add top shadow/border
                        drawLine(
                            color = Gray.copy(alpha = 0.2f),
                            start = androidx.compose.ui.geometry.Offset(0f, 0f),
                            end = androidx.compose.ui.geometry.Offset(size.width, 0f),
                            strokeWidth = 1.dp.toPx()
                        )
                    }
                    .padding(24.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Total Price",
                            color = Gray,
                            fontSize = 12.sp
                        )
                        Text(
                            text = "$${dest.pricePerPerson}",
                            color = PrimaryBlue,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Booking Button Logic
                    Box(modifier = Modifier.width(160.dp)) {
                        when (bookingStatus) {
                            DetailsViewModel.BookingStatus.Idle -> {
                                CustomButton(
                                    text = "Book Now", 
                                    onClick = { viewModel.sendBookingRequest() }
                                )
                            }
                            DetailsViewModel.BookingStatus.Requesting -> {
                                CustomButton(
                                    text = "Requesting...", 
                                    onClick = {}, 
                                    isLoading = true
                                )
                            }
                            DetailsViewModel.BookingStatus.Accepted -> {
                                Button(
                                    onClick = {},
                                    modifier = Modifier.fillMaxWidth().height(50.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF34A853)),
                                    shape = RoundedCornerShape(16.dp)
                                ) {
                                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color.White)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Accepted", color = Color.White, fontWeight = FontWeight.Bold)
                                }
                            }
                            DetailsViewModel.BookingStatus.Rejected -> {
                                Button(
                                    onClick = {},
                                    modifier = Modifier.fillMaxWidth().height(50.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                                    shape = RoundedCornerShape(16.dp)
                                ) {
                                    Text("Rejected", color = Color.White, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }
    } else {
        // Loading state
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = PrimaryBlue)
        }
    }
}

@Composable
fun InfoCard(icon: ImageVector, label: String, value: String) {
    Column(
        modifier = Modifier
            .background(Color(0xFFF5F6F8), RoundedCornerShape(16.dp)) // Light Gray bg
            .padding(vertical = 12.dp, horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(icon, contentDescription = null, tint = Gray)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = label, fontSize = 12.sp, color = Gray)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = value, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
    }
}
