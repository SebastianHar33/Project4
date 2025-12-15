package com.fit2081.assignment3.ui.home

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

/**
 * Entry point for the Home screen.
 *
 * Enables edge-to-edge rendering and sets up the Compose content via [HomeRoute].
 */
class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HomeRoute()
        }
    }
}