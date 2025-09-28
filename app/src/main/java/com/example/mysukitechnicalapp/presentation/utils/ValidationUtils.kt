package com.example.mysukitechnicalapp.presentation.utils

import android.util.Patterns
import com.example.mysukitechnicalapp.domain.model.PasswordRequirement
import com.example.mysukitechnicalapp.domain.model.ValidationResult

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
object ValidationUtils {
    private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")

    fun validateEmail(email: String): ValidationResult {
        return if (EMAIL_REGEX.matches(email)) {
            ValidationResult.Success
        } else {
            ValidationResult.Error("Invalid email format")
        }
    }

    fun validatePassword(password: String): ValidationResult {
        val passwordRegex = Regex(
            "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()\\-_=+\\[\\]{}|;:'\",.<>?/`~])[A-Za-z\\d!@#$%^&*()\\-_=+\\[\\]{}|;:'\\\",.<>?/`~]{8,}$"
        )
        return when {
            password.isBlank() -> ValidationResult.Error("Password is required")
            password.length < 8 -> ValidationResult.Error("Password must be at least 8 characters")
            !passwordRegex.matches(password) ->
                ValidationResult.Error("Password must contain uppercase, lowercase, number, and special character")

            else -> ValidationResult.Success
        }
    }

    fun validateConfirmPassword(password: String, confirmPassword: String): ValidationResult {
        return when {
            confirmPassword.isBlank() -> ValidationResult.Error("Please confirm your password")
            password != confirmPassword -> ValidationResult.Error("Passwords do not match")
            else -> ValidationResult.Success
        }
    }

    fun getPasswordRequirements(password: String): List<PasswordRequirement> {
        return listOf(
            PasswordRequirement("At least 8 characters", password.length >= 8),
            PasswordRequirement("One uppercase letter", password.any { it.isUpperCase() }),
            PasswordRequirement("One lowercase letter", password.any { it.isLowerCase() }),
            PasswordRequirement("One number", password.any { it.isDigit() }),
            PasswordRequirement(
                "One special character",
                password.any { it in "!@#\\\$%^&*()-_=+[]{}|;:'\\\",.<>?/`~" })
        )
    }
}