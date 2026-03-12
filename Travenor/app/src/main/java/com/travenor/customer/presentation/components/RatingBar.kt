package com.travenor.customer.presentation.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.travenor.customer.ui.theme.AccentOrange
import com.travenor.customer.ui.theme.Gray

@Composable
fun RatingBar(
    rating: Double,
    reviewCount: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Star,
            contentDescription = "Rating",
            tint = AccentOrange,
            modifier = Modifier.size(16.dp)
        )
        Text(
            text = " $rating ($reviewCount)",
            fontSize = 12.sp,
            color = Gray
        )
    }
}
