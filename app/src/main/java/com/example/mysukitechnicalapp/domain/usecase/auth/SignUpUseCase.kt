package com.example.mysukitechnicalapp.domain.usecase.auth

import com.example.mysukitechnicalapp.domain.model.RegisterResult
import com.example.mysukitechnicalapp.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
class SignUpUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): RegisterResult {
        return try {
            repository.signUp(email, password).getOrThrow() // throws if failure
            RegisterResult.EmailConfirmationSent(
                "A confirmation email has been sent to $email. Please verify to complete registration."
            )
        } catch (e: Throwable) {
            RegisterResult.Error(e)
        }
    }
}