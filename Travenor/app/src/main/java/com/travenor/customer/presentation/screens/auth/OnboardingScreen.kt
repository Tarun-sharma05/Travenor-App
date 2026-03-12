package com.travenor.customer.presentation.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.travenor.customer.presentation.navigation.ScreenRoutes
import com.travenor.customer.ui.theme.AccentOrange
import com.travenor.customer.ui.theme.PrimaryBlue

// import com.travenor.customer.R // R class not generated yet, will fail build if I include it.
// I will comment out R.drawable references or use a placeholder color box until resources are added.

@Composable
fun OnboardingScreen(navController: NavController) {
    Scaffold(
        bottomBar = {
            Button(
                onClick = { navController.navigate(ScreenRoutes.SignIn) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                shape = MaterialTheme.shapes.medium
            ) {
                Text(
                    text = "Get Started",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Image Placeholder (Since we don't have the drawable yet)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .background(Color.LightGray)
            ) {
                Text(
                    text = "Sailboat Image Here",
                    modifier = Modifier.align(Alignment.Center)
                )
                // Image(
                //     painter = painterResource(id = R.drawable.onboard_sailboat),
                //     contentDescription = "Travel",
                //     contentScale = ContentScale.Crop
                // )
            }
            
            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = buildAnnotatedString {
                    append("Life is short and the\nworld is ")
                    withStyle(style = SpanStyle(color = AccentOrange)) {
                        append("wide")
                    }
                },
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 40.sp,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "At Friends tours and travel, we customize reliable and trustworthy educational tours...",
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                color = Color.Gray,
                lineHeight = 24.sp
            )
        }
    }
}
