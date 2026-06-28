package com.example.rechatsdk_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.ui.navigation.AppNavigation

/**
 * Host/Sample App — The only job of this Activity is to launch the SDK.
 *
 * In a real integration, the client team would call AppNavigation()
 * (or a future REChatSDK.launch() wrapper) from their own Activity.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Launch the full RE Chat SDK UI
            AppNavigation()
        }
    }
}