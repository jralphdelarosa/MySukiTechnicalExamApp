package com.example.mysukitechnicalapp.domain.repository

import com.example.mysukitechnicalapp.data.remote.model.UserSession

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
interface AuthRepository {
    suspend fun signUp(email: String, password: String): Result<Unit>
    suspend fun signIn(email: String, password: String): Result<UserSession>
    suspend fun signOut(): Result<Unit>
}