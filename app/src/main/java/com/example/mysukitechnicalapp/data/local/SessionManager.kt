package com.example.mysukitechnicalapp.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import javax.inject.Inject

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
class SessionManager @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {
    companion object {
        val ACCESS_TOKEN = stringPreferencesKey("access_token")
        val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
    }

    @Volatile
    private var cachedAccessToken: String? = null

    @Volatile
    private var cachedRefreshToken: String? = null


    suspend fun saveUserSession(accessToken: String, refreshToken: String) {
        dataStore.edit { prefs ->
            prefs[ACCESS_TOKEN] = accessToken
            prefs[REFRESH_TOKEN] = refreshToken
        }
        cachedAccessToken = accessToken
        cachedRefreshToken = refreshToken
    }

    suspend fun getAccessToken(): String? {
        if (cachedAccessToken == null) {
            cachedAccessToken = dataStore.data.first()[ACCESS_TOKEN]
        }
        return cachedAccessToken
    }

    suspend fun getRefreshToken(): String? {
        if (cachedRefreshToken == null) {
            cachedRefreshToken = dataStore.data.first()[REFRESH_TOKEN]
        }
        return cachedRefreshToken
    }

    suspend fun isLoggedIn(): Boolean {
        return getAccessToken() != null && getRefreshToken() != null
    }

    suspend fun clearSession() {
        dataStore.edit { prefs ->
            prefs.remove(ACCESS_TOKEN)
            prefs.remove(REFRESH_TOKEN)
        }
        cachedAccessToken = null
        cachedRefreshToken = null
    }
}