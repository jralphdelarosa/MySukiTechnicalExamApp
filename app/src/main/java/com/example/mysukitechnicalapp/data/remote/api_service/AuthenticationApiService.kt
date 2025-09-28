package com.example.mysukitechnicalapp.data.remote.api_service

import com.example.mysukitechnicalapp.data.remote.model.AuthResponse
import com.google.gson.JsonObject
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.QueryMap

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
interface AuthenticationApiService {

    @POST("auth/v1/signup")
    suspend fun signUp(@Body request: Map<String, String>): Response<ResponseBody>

    @POST("auth/v1/token?grant_type=password")
    suspend fun signIn(@Body request: Map<String, String>): Response<AuthResponse>

    // Keep the auth header for sign out since it's an auth endpoint
    @POST("auth/v1/logout")
    suspend fun signOut(@Header("Authorization") authHeader: String): Response<ResponseBody>


    @POST("rest/v1/user_profiles")
    suspend fun createProfile(
        @Body profile: JsonObject
    ): Response<Unit>
}