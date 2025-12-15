package com.fit2081.assignment3

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.platform.LocalContext
import com.fit2081.assignment3.ui.login.LoginActivity
import com.fit2081.assignment3.ui.theme.Assignment3Theme
import com.fit2081.assignment3.ui.welcome.WelcomeRoute

/**
 * The app’s launcher activity.
 *
 * When the app starts, this activity applies edge-to-edge styling,
 * sets up the Compose material theme, and displays the [WelcomeRoute].
 * Tapping “Continue” brings the user to the login screen.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Assignment3Theme {
                val context = LocalContext.current
                WelcomeRoute(
                    onContinue = {
                        context.startActivity(Intent(context, LoginActivity::class.java))
                    }
                )
            }
        }
    }
}