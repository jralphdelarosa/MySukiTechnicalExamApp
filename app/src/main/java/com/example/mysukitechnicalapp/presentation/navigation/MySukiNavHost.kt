package com.example.mysukitechnicalapp.presentation.navigation

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mysukitechnicalapp.domain.model.DeepLinkResult
import com.example.mysukitechnicalapp.presentation.components.CircularLogoWithLoadingRing
import com.example.mysukitechnicalapp.presentation.screen.auth.AuthViewModel
import com.example.mysukitechnicalapp.presentation.screen.auth.LoginScreen
import com.example.mysukitechnicalapp.presentation.screen.main.MainScreen
import com.example.mysukitechnicalapp.presentation.screen.auth.RegisterScreen
import dagger.hilt.android.EntryPointAccessors

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
@Composable
fun MySukiNavHost(
    navController: NavHostController = rememberNavController(),
    deepLinkResult: DeepLinkResult? = null
) {

    LaunchedEffect(deepLinkResult) {
        deepLinkResult?.let {
            navController.navigate("main") {
                popUpTo("login") { inclusive = true }
            }
        }
    }


    NavHost(navController, startDestination = "login") {
        composable("login") { LoginScreen(navController) }
        composable("signup") { RegisterScreen(navController) }
        composable("main") {
            MainScreen(
                deepLinked = deepLinkResult != null,
                navController = navController
            )
        }

    }

}