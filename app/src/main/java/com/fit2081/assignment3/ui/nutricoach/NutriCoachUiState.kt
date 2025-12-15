package com.fit2081.assignment3.ui.nutricoach

import com.fit2081.assignment3.data.remote.FruitInfo
import com.fit2081.assignment3.data.entities.GenAiTip

/**
 * Holds all UI-relevant data for NutriCoach.
 *
 * @property fruitName current text input for fruit lookup
 * @property fruitInfo details returned from the FruityVice API
 * @property fruitError error when lookup fails
 * @property fruitScore HEIFA fruit score for the current user
 * @property showFruitSection whether to show lookup vs. inspirational image
 * @property isGenerating whether an AI tip is being fetched
 * @property aiTip the latest AI-generated motivational message
 * @property allTips history of all saved AI tips
 * @property error any generic error message
 */
data class NutriCoachUiState(
    val userId: String = "",
    val fruitName: String = "",
    val fruitInfo: FruitInfo? = null,
    val fruitError: String? = null,
    val fruitScore: Float = 0f,
    val showFruitSection: Boolean = true,
    val isGenerating: Boolean = false,
    val aiTip: String? = null,
    val tips: List<String> = emptyList(),
    val allTips: List<GenAiTip> = emptyList(),
    val error: String? = null
)