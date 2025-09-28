package com.example.mysukitechnicalapp.data.remote.model

import com.google.gson.annotations.SerializedName

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
data class UserSession(
    @SerializedName("access_token")
    val accessToken: String?,
    @SerializedName("refresh_token")
    val refreshToken: String?,
)