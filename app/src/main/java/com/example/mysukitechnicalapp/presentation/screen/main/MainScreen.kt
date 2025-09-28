package com.example.mysukitechnicalapp.presentation.screen.main

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.mysukitechnicalapp.presentation.dialogs.WelcomeDialog
import com.example.mysukitechnicalapp.presentation.navigation.BottomNavScreen.Companion.bottomNavItems
import com.example.mysukitechnicalapp.presentation.navigation.TabScreenNavHost
import com.example.mysukitechnicalapp.presentation.ui.theme.PrimaryGreen
import com.example.mysukitechnicalapp.presentation.ui.theme.SurfaceLight
import com.example.mysukitechnicalapp.presentation.ui.theme.TextSecondary

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
@Composable
fun MainScreen(
    deepLinked: Boolean,
    navController: NavController
) {
    val mainTabsNavController = rememberNavController()
    var showWelcomeDialog by remember { mutableStateOf(deepLinked) }

    val currentBackStack by mainTabsNavController.currentBackStackEntryAsState()
    val currentRoute = currentBackStack?.destination?.route

    Scaffold(
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .background(SurfaceLight)
                    .navigationBarsPadding(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                bottomNavItems.forEach { screen ->
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clickable {
                                mainTabsNavController.navigate(screen.route) {
                                    popUpTo("home") { inclusive = false }
                                }
                            },
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                screen.icon,
                                contentDescription = screen.label,
                                tint = if (currentRoute == screen.route) PrimaryGreen else TextSecondary,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = screen.label,
                            fontSize = 11.sp,
                            color = if (currentRoute == screen.route) PrimaryGreen else TextSecondary,
                            textAlign = TextAlign.Center,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        val contentPadding = innerPadding

        Box(modifier = Modifier.padding(contentPadding)) {
            TabScreenNavHost(
                navController = mainTabsNavController,
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("main") { inclusive = true }
                    }
                }
            )
        }

        if (showWelcomeDialog) {
            WelcomeDialog(onDismiss = { showWelcomeDialog = false })
        }
    }
}
