package com.fit2081.assignment3.ui.questionnaire

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.fit2081.assignment3.ui.home.HomeActivity
import com.fit2081.assignment3.ui.theme.Assignment3Theme
import android.content.Context
import android.content.Intent
import androidx.core.content.edit

/**
 * Hosts the food intake questionnaire flow.
 *
 * On creation, it shows the QuestionnaireRoute. When the user finishes,
 * it marks the questionnaire complete in SharedPreferences and navigates to HomeActivity.
 */
class QuestionnaireActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Assignment3Theme {
                QuestionnaireRoute(
                    onDone = {
                        // Mark questionnaire as complete
                        getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
                            .edit {
                                putBoolean("hasCompletedQuestionnaire", true)
                            }

                        // Navigate to Home
                        startActivity(Intent(this, HomeActivity::class.java))
                        finish()
                    }
                )
            }
        }
    }
}