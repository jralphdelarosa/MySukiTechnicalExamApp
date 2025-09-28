package com.example.mysukitechnicalapp.data.remote.interceptor

import com.example.mysukitechnicalapp.data.local.SessionManager

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */

import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by John Ralph Dela Rosa on 8/29/2025.
 */
@Singleton
class AuthTokenInterceptor @Inject constructor(
    private val sessionManager: SessionManager
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()

        val isAuthEndpoint = originalRequest.url.encodedPath.contains("/auth/v1/")

        if (isAuthEndpoint) {
            return chain.proceed(originalRequest)
        }

        val accessToken = runBlocking { sessionManager.getAccessToken() }

        val requestWithToken = if (accessToken != null) {
            originalRequest.newBuilder()
                .header("Authorization", "Bearer $accessToken")
                .build()
        } else {
            originalRequest
        }

        return chain.proceed(requestWithToken)
    }
}