package com.example.mysukitechnicalapp.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.mysukitechnicalapp.presentation.screen.home.HomeScreen
import com.example.mysukitechnicalapp.presentation.screen.settings.SettingsScreen

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
@Composable
fun TabScreenNavHost(
    navController: NavHostController,
    onLogout: () -> Unit
) {
    NavHost(navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
            )
        }
        composable("settings") {
            SettingsScreen(
                onLogoutClick = onLogout
            )
        }
    }
}

sealed class BottomNavScreen(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    object Home : BottomNavScreen("home", "Home", Icons.Default.Home)
    object Settings : BottomNavScreen("settings", "Settings", Icons.Default.Settings)

    companion object {
        val bottomNavItems = listOf(Home, Settings)
    }
}