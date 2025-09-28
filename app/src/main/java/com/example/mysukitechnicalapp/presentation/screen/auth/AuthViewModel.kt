package com.example.mysukitechnicalapp.presentation.screen.auth

import android.content.Intent
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mysukitechnicalapp.data.remote.model.UserSession
import com.example.mysukitechnicalapp.domain.model.RegisterResult
import com.example.mysukitechnicalapp.domain.model.ValidationResult
import com.example.mysukitechnicalapp.domain.usecase.auth.LoginUseCase
import com.example.mysukitechnicalapp.domain.usecase.auth.SignUpUseCase
import com.example.mysukitechnicalapp.presentation.utils.ValidationUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
@HiltViewModel
class AuthViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val signUpUseCase: SignUpUseCase
) : ViewModel() {

    var loginState by mutableStateOf<Result<UserSession>?>(null)
        private set

    var registerState by mutableStateOf<RegisterResult?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var isRegistering by mutableStateOf(false)
        private set


    var emailValidation by mutableStateOf<ValidationResult>(ValidationResult.Success)
        private set

    var passwordValidation by mutableStateOf<ValidationResult>(ValidationResult.Success)
        private set

    var confirmPasswordValidation by mutableStateOf<ValidationResult>(ValidationResult.Success)
        private set

    fun login(email: String, password: String) {
        viewModelScope.launch {
            isLoading = true
            loginState = loginUseCase(email, password)
            isLoading = false
        }
    }

    fun register(email: String, password: String, confirmPassword: String) {
        // Validate before making network call
        val emailResult = ValidationUtils.validateEmail(email)
        val passwordResult = ValidationUtils.validatePassword(password)
        val confirmResult = ValidationUtils.validateConfirmPassword(password, confirmPassword)

        emailValidation = emailResult
        passwordValidation = passwordResult
        confirmPasswordValidation = confirmResult

        // Only proceed if all validation passes
        if (emailResult is ValidationResult.Success &&
            passwordResult is ValidationResult.Success &&
            confirmResult is ValidationResult.Success) {

            viewModelScope.launch {
                isRegistering = true
                registerState = signUpUseCase(email.trim(), password)
                isRegistering = false
            }
        }
    }

    // Optional: Real-time validation methods
    fun validateEmailRealtime(email: String) {
        emailValidation = ValidationUtils.validateEmail(email)
    }

    fun validatePasswordRealtime(password: String) {
        passwordValidation = ValidationUtils.validatePassword(password)
    }

    fun validateConfirmPasswordRealtime(password: String, confirmPassword: String) {
        confirmPasswordValidation = ValidationUtils.validateConfirmPassword(password, confirmPassword)
    }
}