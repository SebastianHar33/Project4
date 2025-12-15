package com.fit2081.assignment3.ui.home

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fit2081.assignment3.ui.insight.InsightActivity
import com.fit2081.assignment3.ui.nutricoach.NutriCoachActivity
import com.fit2081.assignment3.ui.questionnaire.QuestionnaireActivity
import com.fit2081.assignment3.ui.settings.SettingsActivity

/**
 * Hosts the logic for the Home screen:
 * 1. Creates the [HomeViewModel] (via [HomeViewModelFactory]).
 * 2. Observes its [HomeUiState].
 * 3. Hooks up navigation callbacks for edit, insights, coach, and settings.
 */
@Composable
fun HomeRoute() {
    val ctx = LocalContext.current
    val vm: HomeViewModel = viewModel(
        factory = HomeViewModelFactory(ctx)
    )
    val state by vm.uiState.collectAsState()

    HomeScreen(
        uiState        = state,
        onEdit         = {
            Intent(ctx, QuestionnaireActivity::class.java).apply {
                putExtra("editMode", true)
                ctx.startActivity(this)
            }
        },
        onSeeAllScores = {
            ctx.startActivity(Intent(ctx, InsightActivity::class.java))
        },
        onNutriCoach   = {
            ctx.startActivity(Intent(ctx, NutriCoachActivity::class.java))
        },
        onSettings     = {
            ctx.startActivity(Intent(ctx, SettingsActivity::class.java))
        }
    )
}

/**
 * Factory to supply a [HomeViewModel] instance with its required [Context].
 */
class HomeViewModelFactory(private val ctx: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return HomeViewModel(ctx) as T
    }
}