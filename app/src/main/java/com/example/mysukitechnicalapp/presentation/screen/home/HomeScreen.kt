package com.example.mysukitechnicalapp.presentation.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mysukitechnicalapp.presentation.ui.theme.BackgroundLight
import com.example.mysukitechnicalapp.presentation.ui.theme.PrimaryGreen
import com.example.mysukitechnicalapp.presentation.ui.theme.SurfaceLight
import com.example.mysukitechnicalapp.presentation.ui.theme.TealAccent
import com.example.mysukitechnicalapp.presentation.ui.theme.TextPrimary
import com.example.mysukitechnicalapp.presentation.ui.theme.TextSecondary

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
@Composable
fun HomeScreen() {
    val items = listOf(
        "Track your progress",
        "Stay connected with updates",
        "Explore new features",
        "Securely manage your account"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .padding(16.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Welcome Back!",
                style = MaterialTheme.typography.headlineMedium.copy(
                    color = PrimaryGreen
                )
            )
            Text(
                text = "Here’s what’s new today:",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = TextSecondary
                )
            )

            // Dummy items
            items.forEach { item ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = SurfaceLight
                    ),
                    elevation = CardDefaults.cardElevation(4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = item,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                color = TextPrimary
                            )
                        )
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = null,
                            tint = TealAccent
                        )
                    }
                }
            }
        }
    }
}