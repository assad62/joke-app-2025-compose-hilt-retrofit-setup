package com.assad.myapplication.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.assad.myapplication.ui.theme.JokeButtonYellow

@Composable
fun JokeScreen(
    modifier: Modifier = Modifier,
    vm: JokeScreenViewModel = hiltViewModel()
) {

    val uiState by vm.uiState.collectAsStateWithLifecycle()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp), // Overall screen padding
            horizontalAlignment = Alignment.CenterHorizontally,
            // This arrangement pins the title and button,
            // while the 'weight(1f)' fills the middle.
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Daily Chuckle",
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp // Larger title
            )

            // This Box will fill all available space,
            // centering the joke text vertically.
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f) // <-- This is the magic
                    .padding(vertical = 24.dp), // Adds breathing room
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = uiState.joke ?: "...", // Use placeholder
                    fontWeight = FontWeight.Normal, // Easier to read
                    fontSize = 20.sp, // Larger content text
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(horizontal = 16.dp) // Prevents text from hitting edges
                        .verticalScroll(rememberScrollState()) // For long jokes
                )
            }

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp), // Taller, more prominent button
                onClick = { vm.getJoke() },
                enabled = !uiState.isLoading,
                colors = ButtonDefaults.buttonColors(
                    containerColor = JokeButtonYellow,
                    contentColor = Color.Black
                ),
                // Add softer, rounded corners
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    "Get Joke",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // This overlays the content in the center
        if (uiState.isLoading) {
            CircularProgressIndicator()
        }
    }
}