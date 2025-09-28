package com.example.mysukitechnicalapp.presentation.screen.settings

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.mysukitechnicalapp.presentation.components.CircularLogoWithLoadingRing
import com.example.mysukitechnicalapp.presentation.components.MySukiButton
import com.example.mysukitechnicalapp.presentation.ui.theme.BackgroundLight
import com.example.mysukitechnicalapp.presentation.ui.theme.GoldAccent
import com.example.mysukitechnicalapp.presentation.ui.theme.PrimaryGreen
import com.example.mysukitechnicalapp.presentation.ui.theme.TextPrimary

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel(),
    onLogoutClick: () -> Unit
) {
    val context = LocalContext.current
    var showLogoutLoading by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.logoutState.collect { state ->
            when (state) {
                SettingsViewModel.LogoutState.Loading -> showLogoutLoading = true
                SettingsViewModel.LogoutState.Success -> {
                    showLogoutLoading = false
                    Toast.makeText(context, "👋 See you next time!", Toast.LENGTH_SHORT).show()
                    onLogoutClick()
                }
                SettingsViewModel.LogoutState.Error -> { /* handle error */ }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineSmall,
            color = TextPrimary, // Header color
            modifier = Modifier
                .padding(bottom = 32.dp)
                .align(Alignment.Start)
        )

        MySukiButton(
            text = "Logout",
            iconImage = Icons.Default.ExitToApp,
            onClick = {
                showLogoutLoading = true
                viewModel.logout()
            }
        )

        if (showLogoutLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(BackgroundLight.copy(alpha = 0.6f))
                    .clickable(enabled = false) {},
                contentAlignment = Alignment.Center
            ) {
                CircularLogoWithLoadingRing(
                    ringColor = PrimaryGreen
                )
            }
        }
    }
}
