package com.example.mysukitechnicalapp.presentation.screen.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.mysukitechnicalapp.R
import com.example.mysukitechnicalapp.presentation.components.CircularLogoWithLoadingRing
import com.example.mysukitechnicalapp.presentation.components.MySukiButton
import com.example.mysukitechnicalapp.presentation.components.MySukiTextField
import com.example.mysukitechnicalapp.presentation.ui.theme.BackgroundDark
import com.example.mysukitechnicalapp.presentation.ui.theme.BackgroundLight
import com.example.mysukitechnicalapp.presentation.ui.theme.ErrorRed
import com.example.mysukitechnicalapp.presentation.ui.theme.PrimaryGreen
import com.example.mysukitechnicalapp.presentation.ui.theme.TealAccent

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
@Composable
fun LoginScreen(
    navController: NavHostController,
    viewModel: AuthViewModel = hiltViewModel()
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val loginResult = viewModel.loginState

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundLight) // ✅ consistent background
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.mysuki_logo),
                contentDescription = "MySuki Logo",
                modifier = Modifier
                    .size(128.dp)
                    .align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                "Welcome Back!",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryGreen // ✅ brand green headline
            )

            Spacer(Modifier.height(32.dp))

            MySukiTextField(
                value = email,
                onValueChange = { email = it },
                label = "Email"
            )

            Spacer(Modifier.height(16.dp))

            MySukiTextField(
                value = password,
                onValueChange = { password = it },
                label = "Password",
                isPassword = true
            )

            Spacer(Modifier.height(24.dp))

            MySukiButton(
                text = "Login",
                onClick = { viewModel.login(email, password) }
            )

            Spacer(Modifier.height(16.dp))

            TextButton(
                onClick = { navController.navigate("signup") }
            ) {
                Text(
                    "Don't have an account? Sign Up",
                    color = TealAccent
                )
            }

            loginResult?.onSuccess {
                navController.navigate("main")
            }

            loginResult?.onFailure {
                val errorMessage = it.message ?: "Unknown error"
                println("Login error: $errorMessage") // <-- check your logs

                val displayMessage = when {
                    errorMessage.contains("confirm", ignoreCase = true) &&
                            errorMessage.contains("email", ignoreCase = true) ->
                        "Email not confirmed. Please confirm your email, or wait a few seconds after confirming."
                    errorMessage.contains("invalid", ignoreCase = true) &&
                            errorMessage.contains("credentials", ignoreCase = true) ->
                                "Incorrect Email or Password"

                    else -> errorMessage
                }

                Text(
                    text = displayMessage,
                    color = ErrorRed,
                    fontSize = 14.sp
                )
            }
        }
    }

    // Fullscreen overlay loading
    if (viewModel.isLoading) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundDark.copy(alpha = 0.6f)),
            contentAlignment = Alignment.Center
        ) {
            CircularLogoWithLoadingRing(ringColor = PrimaryGreen)
        }
    }
}
