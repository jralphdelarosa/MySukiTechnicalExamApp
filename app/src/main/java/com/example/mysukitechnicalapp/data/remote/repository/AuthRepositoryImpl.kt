package com.example.mysukitechnicalapp.data.remote.repository

import android.util.Log
import com.example.mysukitechnicalapp.data.local.SessionManager
import com.example.mysukitechnicalapp.data.remote.api_service.AuthenticationApiService
import com.example.mysukitechnicalapp.data.remote.model.UserSession
import com.example.mysukitechnicalapp.domain.model.RegisterResult
import com.example.mysukitechnicalapp.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
class AuthRepositoryImpl @Inject constructor(
    private val apiService: AuthenticationApiService,
    private val sessionManager: SessionManager
): AuthRepository {
    
    companion object{
        const val TAG = "AuthRepository"
    }

    override suspend fun signUp(email: String, password: String): Result<Unit> {
        return try {
            Log.d(TAG, "=== SIGN UP DEBUG ===")
            Log.d(TAG, "Email: $email")
            Log.d(TAG, "Password length: ${password.length}")

            val requestBody = mapOf("email" to email, "password" to password)
            Log.d(TAG, "Request body: $requestBody")

            val response = apiService.signUp(requestBody)
            val raw = response.body()?.toString()

            Log.d(TAG, "=== SIGN UP RESPONSE ===")
            Log.d(TAG, "Status: ${response.code()}")
            Log.d(TAG, "Headers:")
            response.headers().forEach { header ->
                Log.d(TAG, "  ${header.first}: ${header.second}")
            }
            Log.d(TAG, "Response body: $raw")

            if (response.isSuccessful) {
                Log.d(TAG, "Sign up successful - confirmation email sent")
                Result.success(Unit)
            } else {
                val errorBody = response.errorBody()?.string()
                Log.e(
                    TAG,
                    "Sign up failed - Status: ${response.code()}, Error: $errorBody"
                )
                Result.failure(Exception("Signup failed: $errorBody"))
            }
        } catch (e: Exception) {
            Log.e(TAG, "Sign up exception", e)
            Result.failure(e)
        }
    }

    override suspend fun signIn(email: String, password: String): Result<UserSession> {
        return try {
            val requestBody = mapOf("email" to email, "password" to password)
            val response = apiService.signIn(requestBody)

            if (response.isSuccessful) {
                val authResponse = response.body()
                Log.d(TAG, "Auth response: $authResponse")

                if (authResponse?.access_token != null &&
                    authResponse.refresh_token != null &&
                    authResponse.user?.id != null
                ) {
                    sessionManager.saveUserSession(
                        authResponse.access_token,
                        authResponse.refresh_token
                    )

                    Result.success(
                        UserSession(
                            authResponse.access_token,
                            authResponse.refresh_token
                        )
                    )
                } else {
                    Result.failure(Exception("Missing token or user ID"))
                }
            } else {
                val errorBody = response.errorBody()?.string()
                Log.e(TAG, "Login failed: ${response.code()} - $errorBody")

                val message = errorBody ?: "Login failed with code ${response.code()}"
                Result.failure(Exception(message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun signOut(): Result<Unit> {
        return try {
            Log.d(TAG, "=== UNIVERSAL SIGN OUT START ===")

            val accessToken = sessionManager.getAccessToken()

            if (accessToken == null) {
                Log.w(TAG, "No access token found for Supabase sign out")

                sessionManager.clearSession()
                return Result.success(Unit)
            }

            val response = apiService.signOut("Bearer $accessToken")

            if (response.isSuccessful) {
                Log.d(TAG, "Supabase sign out successful")

                // 3. Clear local session data
                sessionManager.clearSession()
                Log.d(TAG, "Local session cleared")

                Result.success(Unit)
            } else {
                val errorBody = response.errorBody()?.string()
                Log.e(
                    TAG,
                    "Supabase sign out failed: ${response.code()}, Error: $errorBody"
                )

                sessionManager.clearSession()
                Result.failure(Exception("Server sign out failed: $errorBody"))
            }

        } catch (e: Exception) {
            Log.e(TAG, "Sign out exception", e)

            Result.failure(e)
        }
    }
}