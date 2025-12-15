package com.fit2081.assignment3.ui.register

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.fit2081.assignment3.ui.theme.Assignment3Theme

/**
 * Entry point Activity for the user registration flow.
 *
 * Reads an optional `initialUserId` from the Intent extras, then
 * launches a Compose UI using [RegisterRoute] to drive the rest
 * of the registration process. Finishes itself when registration
 * is complete.
 */
class RegisterActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val initialUserId = intent.getStringExtra("initialUserId") ?: ""

        setContent {
            Assignment3Theme {
                RegisterRoute(
                    initialUserId = initialUserId,
                    onFinished    = { finish() }
                )
            }
        }
    }
}