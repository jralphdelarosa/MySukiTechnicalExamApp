package com.example.mysukitechnicalapp.presentation.screen.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.mysukitechnicalapp.R
import com.example.mysukitechnicalapp.domain.model.RegisterResult
import com.example.mysukitechnicalapp.domain.model.ValidationResult
import com.example.mysukitechnicalapp.presentation.components.CircularLogoWithLoadingRing
import com.example.mysukitechnicalapp.presentation.components.MySukiButton
import com.example.mysukitechnicalapp.presentation.components.MySukiTextField
import com.example.mysukitechnicalapp.presentation.ui.theme.BackgroundLight
import com.example.mysukitechnicalapp.presentation.ui.theme.ErrorRed
import com.example.mysukitechnicalapp.presentation.ui.theme.GoldAccent
import com.example.mysukitechnicalapp.presentation.ui.theme.PrimaryGreen
import com.example.mysukitechnicalapp.presentation.ui.theme.SuccessGreen
import com.example.mysukitechnicalapp.presentation.utils.ValidationUtils

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
@Composable
fun RegisterScreen(
    navController: NavHostController,
    viewModel: AuthViewModel = hiltViewModel()
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    val registerResult = viewModel.registerState

    // Check if form is valid
    val isFormValid = remember(email, password, confirmPassword) {
        ValidationUtils.validateEmail(email) is ValidationResult.Success &&
                ValidationUtils.validatePassword(password) is ValidationResult.Success &&
                ValidationUtils.validateConfirmPassword(password, confirmPassword) is ValidationResult.Success &&
                email.isNotBlank() && password.isNotBlank() && confirmPassword.isNotBlank()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundLight)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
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
                "Create Account",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryGreen
            )

            Spacer(Modifier.height(32.dp))

            // Email Field
            MySukiTextField(
                value = email,
                onValueChange = {
                    email = it
                    viewModel.validateEmailRealtime(it)
                },
                label = "Email"
            )
            if (viewModel.emailValidation is ValidationResult.Error) {
                Text(
                    text = (viewModel.emailValidation as ValidationResult.Error).message,
                    color = ErrorRed,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
            }

            Spacer(Modifier.height(16.dp))

            // Password Field
            MySukiTextField(
                value = password,
                onValueChange = {
                    password = it
                    viewModel.validatePasswordRealtime(it)
                },
                label = "Password",
                isPassword = true
            )
            if (viewModel.passwordValidation is ValidationResult.Error) {
                Text(
                    text = (viewModel.passwordValidation as ValidationResult.Error).message,
                    color = ErrorRed,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
            }

            if (password.isNotEmpty()) {
                val requirements = ValidationUtils.getPasswordRequirements(password)
                Column(modifier = Modifier.padding(start = 16.dp, top = 4.dp)) {
                    requirements.forEach { requirement ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (requirement.met) "✅" else "❌",
                                fontSize = 10.sp
                            )
                            Text(
                                text = " ${requirement.text}",
                                fontSize = 10.sp,
                                color = if (requirement.met) SuccessGreen else ErrorRed
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Confirm Password Field
            MySukiTextField(
                value = confirmPassword,
                onValueChange = {
                    confirmPassword = it
                    viewModel.validateConfirmPasswordRealtime(password, it)
                },
                label = "Confirm Password",
                isPassword = true
            )
            if (viewModel.confirmPasswordValidation is ValidationResult.Error) {
                Text(
                    text = (viewModel.confirmPasswordValidation as ValidationResult.Error).message,
                    color = ErrorRed,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
            }

            Spacer(Modifier.height(24.dp))

            MySukiButton(
                text = "Sign Up",
                onClick = {
                    viewModel.register(email, password, confirmPassword)
                },
                enabled = isFormValid && !viewModel.isRegistering
            )

            Spacer(Modifier.height(16.dp))
            TextButton(onClick = {
                navController.navigate("login")
            }) {
                Text(
                    "Already have an account? Log in",
                    color = GoldAccent,
                    fontSize = 14.sp
                )
            }

            // Success/Error Messages
            registerResult?.let { result ->
                Spacer(Modifier.height(16.dp))
                when (result) {
                    is RegisterResult.EmailConfirmationSent -> {
                        Text(
                            "Email sent to your email",
                            color = SuccessGreen,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    else -> {
                        Text(
                            text = "Sign-up failed",
                            color = ErrorRed,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }

        // Loading overlay
        if (viewModel.isLoading || viewModel.isRegistering) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0x80000000)),
                contentAlignment = Alignment.Center
            ) {
                CircularLogoWithLoadingRing()
            }
        }
    }
}
