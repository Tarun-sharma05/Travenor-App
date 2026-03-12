package com.travenor.customer.presentation.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.travenor.customer.presentation.components.DestinationCard
import com.travenor.customer.presentation.components.UserAvatar
import com.travenor.customer.presentation.navigation.ScreenRoutes
import com.travenor.customer.presentation.viewmodels.HomeViewModel
import com.travenor.customer.ui.theme.AccentOrange
import com.travenor.customer.ui.theme.PrimaryBlue
import com.travenor.customer.ui.theme.TextDark
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = koinViewModel()
) {
    val destinations by viewModel.destinations.collectAsState()
    
    // Mock user for Header
    val userName = "Leonardo" 
    val userAvatar = "" 

    Scaffold(
        containerColor = com.travenor.customer.ui.theme.BackgroundLight
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // 1. Header
            HomeHeader(
                userName = userName,
                avatarUrl = userAvatar,
                onNotificationClick = { navController.navigate(ScreenRoutes.Notifications) }
            )

            // 2. Title
            Text(
                text = buildAnnotatedString {
                    append("Explore the\nBeautiful ")
                    withStyle(style = SpanStyle(color = AccentOrange)) {
                        append("world!")
                    }
                },
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 40.sp,
                color = TextDark,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 3. Search Bar
            SearchComponent(
                onSearchClick = { navController.navigate(ScreenRoutes.Search) }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 4. Categories
            val categories = listOf("All", "Beach", "Mountain", "Forest", "City", "History")
            val selectedCategory by viewModel.selectedCategory.collectAsState()
            
            LazyRow(
                contentPadding = PaddingValues(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(categories) { category ->
                    CategoryItem(
                        name = category,
                        isSelected = selectedCategory == category,
                        onClick = { viewModel.onCategorySelected(category) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 5. Popular Destinations
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = "Best Destination",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
                Text(
                    text = "View all",
                    fontSize = 14.sp,
                    color = PrimaryBlue,
                    modifier = Modifier.clickable { navController.navigate(ScreenRoutes.Search) }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyRow(
                contentPadding = PaddingValues(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(destinations) { destination ->
                    DestinationCard(
                        destination = destination,
                        onClick = {
                            navController.navigate(ScreenRoutes.Details(destination.id))
                        },
                        modifier = Modifier.width(280.dp)
                    )
                }
            }
        }
    }
}
