package com.example.mysukitechnicalapp.presentation

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.util.Base64
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.mysukitechnicalapp.data.local.SessionManager
import com.example.mysukitechnicalapp.data.remote.model.UserSession
import com.example.mysukitechnicalapp.domain.model.DeepLinkResult
import com.example.mysukitechnicalapp.domain.repository.AuthRepository
import com.example.mysukitechnicalapp.presentation.navigation.MySukiNavHost
import com.example.mysukitechnicalapp.presentation.screen.auth.AuthViewModel
import com.example.mysukitechnicalapp.presentation.ui.theme.MySukiTechnicalAppTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import org.json.JSONObject
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val viewModel: AuthViewModel = ViewModelProvider(this@MainActivity)[AuthViewModel::class.java]
        val deepLinkData = extractDeepLink(intent)

        handleNotificationIntent(intent)

        if (deepLinkData != null && deepLinkData.fromConfirmation) {
            lifecycleScope.launch {
                sessionManager.saveUserSession(deepLinkData.accessToken, deepLinkData.refreshToken)
            }
        }


        setContent {
            MySukiTechnicalAppTheme{
                MySukiNavHost(deepLinkResult = deepLinkData)
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleNotificationIntent(intent)
        setIntent(intent) // Update the intent reference
    }


    private fun extractDeepLink(intent: Intent?): DeepLinkResult? {
        val uri = intent?.data ?: return null
        val fragment = uri.fragment ?: return null
        val params = fragment.split("&").associate {
            val (k, v) = it.split("=")
            k to v
        }

        val accessToken = params["access_token"]
        val refreshToken = params["refresh_token"]
        val userId = params["user_id"] ?: decodeSubFromToken(accessToken)

        return if (!accessToken.isNullOrBlank() && !refreshToken.isNullOrBlank() && !userId.isNullOrBlank()) {
            DeepLinkResult(accessToken, refreshToken, userId)
        } else null
    }

    private fun decodeSubFromToken(token: String?): String? {
        return try {
            val payload = token?.split(".")?.getOrNull(1)
            val decoded = payload?.let { String(Base64.decode(it, Base64.URL_SAFE)) }
            val json = JSONObject(decoded ?: return null)
            json.getString("sub")
        } catch (e: Exception) {
            null
        }
    }

    private fun handleNotificationIntent(intent: Intent?) {
        intent?.let {
            val navigateTo = it.getStringExtra("navigate_to")
            val recipeId = it.getStringExtra("recipe_id")
            val notificationId = it.getStringExtra("notification_id")

            Log.d("MainActivity", "Handling notification intent: $navigateTo")

            when (navigateTo) {
                "recipe_detail" -> {
                    recipeId?.let { id ->
                        Log.d("MainActivity", "Navigate to recipe: $id")
                        // Add your navigation logic here
                        // For example: navController.navigate("recipe_detail/$id")
                    }
                }
                "notifications" -> {
                    Log.d("MainActivity", "Navigate to notifications")
                    // Add your navigation logic here
                    // For example: navController.navigate("notifications")
                }
            }

            // Mark notification as read if notification_id is present
            notificationId?.let { id ->
                Log.d("MainActivity", "Mark notification as read: $id")
                // You can call your ViewModel method here
            }
        }
    }
}
