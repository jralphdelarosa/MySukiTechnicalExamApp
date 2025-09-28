package com.example.mysukitechnicalapp.data.remote.model

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
data class AuthResponse(
    val access_token: String?,
    val refresh_token: String?,
    val user: SupabaseUser?
)

data class SupabaseUser(
    val id: String,
    val email: String
)
