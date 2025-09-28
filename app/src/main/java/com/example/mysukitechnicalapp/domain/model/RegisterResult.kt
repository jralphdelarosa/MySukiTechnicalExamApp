package com.example.mysukitechnicalapp.domain.model

import com.example.mysukitechnicalapp.data.remote.model.UserSession

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
sealed class RegisterResult {
    data class EmailConfirmationSent(val message: String) : RegisterResult()
    data class Success(val session: UserSession) : RegisterResult()
    data class Error(val error: Throwable) : RegisterResult()
}