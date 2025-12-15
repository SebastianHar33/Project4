package com.fit2081.assignment3.ui.insight

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.fit2081.assignment3.data.repositories.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/**
 * ViewModel for InsightScreen.
 *
 * Loads the current user’s scores from the repository,
 * builds a per-category breakdown and total, and exposes
 * it as a [StateFlow] of [InsightUiState].
 */
class InsightViewModel(
    private val repo: UserRepository,
    context: Context
) : ViewModel() {

    private val prefs = context.getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
    private val userId = prefs.getString("loggedInUserId","") ?: ""

    private val _uiState = MutableStateFlow(InsightUiState())
    val uiState: StateFlow<InsightUiState> = _uiState

    init {
        viewModelScope.launch(Dispatchers.IO) {
            // 1) fetch the User entity
            val user = repo.getById(userId)
            // 2) build breakdown
            val cats = listOf(
                Triple("Vegetables",    user?.vegetablesHeifaScoreMale,    user?.vegetablesHeifaScoreFemale),
                Triple("Fruits",        user?.fruitHeifaScoreMale,         user?.fruitHeifaScoreFemale),
                Triple("Grains & Cereals", user?.grainsCerealsHeifaScoreMale, user?.grainsCerealsHeifaScoreFemale),
                Triple("Whole Grains",     user?.wholeGrainsHeifaScoreMale,  user?.wholeGrainsHeifaScoreFemale),
                Triple("Meat & Alt.",      user?.meatAlternativesHeifaScoreMale, user?.meatAlternativesHeifaScoreFemale),
                Triple("Dairy & Alt.",     user?.dairyAlternativesHeifaScoreMale, user?.dairyAlternativesHeifaScoreFemale),
                Triple("Water",            user?.waterHeifaScoreMale,         user?.waterHeifaScoreFemale),
                Triple("Unsat. Fats",      user?.unsaturatedFatHeifaScoreMale, user?.unsaturatedFatHeifaScoreFemale),
                Triple("Sodium",           user?.sodiumHeifaScoreMale,        user?.sodiumHeifaScoreFemale),
                Triple("Sugar",            user?.sugarHeifaScoreMale,         user?.sugarHeifaScoreFemale),
                Triple("Alcohol",          user?.alcoholHeifaScoreMale,       user?.alcoholHeifaScoreFemale),
                Triple("Discretionary",    user?.discretionaryHeifaScoreMale, user?.discretionaryHeifaScoreFemale)
            )

            val breakdown = cats.map { (name, m, f) ->
                // decide which to pick based on gender
                val raw = if (user?.sex.equals("Male", true)) m else f
                val score = raw?.roundToInt() ?: 0
                // your maxes are all 10 except water & fats (5) and discretionary (10)
                val max = when (name) {
                    "Water", "Unsat. Fats", "Alcohol" -> 5
                    else                              -> 10
                }
                CategoryScore(name, score, max)
            }

            // 3) total
            val total = if (user?.sex.equals("Male", true))
                user?.heifaTotalScoreMale?.roundToInt() ?: 0
            else
                user?.heifaTotalScoreFemale?.roundToInt() ?: 0

            _uiState.update {
                it.copy(
                    userId     = user?.name.orEmpty(),
                    totalScore = total,
                    breakdown  = breakdown,
                    isLoading  = false
                )
            }
        }
    }

    /**
     * Factory to create this ViewModel with its required repo and context.
     */
    class Factory(
        private val repo: UserRepository,
        private val ctx:  Context
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return InsightViewModel(repo, ctx) as T
        }
    }
}