package com.example.mysukitechnicalapp.domain.model

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
sealed class ValidationResult {
    object Success : ValidationResult()
    data class Error(val message: String) : ValidationResult()
}