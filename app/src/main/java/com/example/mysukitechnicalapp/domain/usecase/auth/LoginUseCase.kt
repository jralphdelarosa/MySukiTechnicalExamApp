package com.example.mysukitechnicalapp.domain.usecase.auth

import com.example.mysukitechnicalapp.data.remote.model.UserSession
import com.example.mysukitechnicalapp.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
class LoginUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): Result<UserSession> {
        return repository.signIn(email, password)
    }
}