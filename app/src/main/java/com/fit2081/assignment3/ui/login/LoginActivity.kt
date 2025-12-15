package com.fit2081.assignment3.ui.login

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.fit2081.assignment3.ui.home.HomeActivity
import com.fit2081.assignment3.ui.questionnaire.QuestionnaireActivity
import com.fit2081.assignment3.ui.register.RegisterActivity
import com.fit2081.assignment3.ui.theme.Assignment3Theme
import androidx.core.content.edit

/**
 * Entry point for user authentication.
 *
 * - On launch, checks SharedPreferences for an existing session:
 *   • If logged in and questionnaire complete → HomeActivity
 *   • If logged in but questionnaire pending → QuestionnaireActivity
 * - Otherwise shows the Compose-based [LoginRoute] UI.
 */
class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // session check
        val prefs = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        if (prefs.getBoolean("isLoggedIn", false)) {
            val hasCompletedQuestionnaire = prefs.getBoolean("hasCompletedQuestionnaire", false)

            val destinationActivity = if (hasCompletedQuestionnaire) {
                HomeActivity::class.java
            } else {
                QuestionnaireActivity::class.java
            }

            startActivity(Intent(this, destinationActivity))
            finish()
            return
        }

        enableEdgeToEdge()
        setContent {
            Assignment3Theme {
                LoginRoute(
                    onLoginSuccess = { userId ->
                        // mark session
                        prefs.edit {
                            putBoolean("isLoggedIn", true)
                                .putString("loggedInUserId", userId)
                        }

                        val hasCompletedQuestionnaire = prefs.getBoolean("hasCompletedQuestionnaire", false)

                        val destinationActivity = if (hasCompletedQuestionnaire) {
                            HomeActivity::class.java
                        } else {
                            QuestionnaireActivity::class.java
                        }

                        startActivity(Intent(this, destinationActivity))
                        finish()
                    },
                    onRegister = { userId ->
                        // navigate into the Register flow
                        startActivity(
                            Intent(this, RegisterActivity::class.java)
                                .putExtra("initialUserId", userId)
                        )
                    }
                )
            }
        }
    }
}