package com.example.mysukitechnicalapp.domain.model

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
data class DeepLinkResult(
    val accessToken: String,
    val refreshToken: String,
    val userId: String,
    val fromConfirmation: Boolean = true // default true since only the deeplink sets it
)