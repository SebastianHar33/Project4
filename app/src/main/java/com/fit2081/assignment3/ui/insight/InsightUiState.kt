package com.fit2081.assignment3.ui.insight

/**
 * Represents one category’s score and its maximum.
 *
 * Used to drive the visual breakdown bars.
 */
data class CategoryScore(
    val name: String,
    val score: Int,
    val max: Int
)

/**
 * UI state for the insights screen.
 *
 * @property userId     Displayed name of the current user
 * @property totalScore Sum of all individual scores (out of 100)
 * @property breakdown  List of per-category scores
 * @property isLoading  True while data is being fetched
 */
data class InsightUiState(
    val userId:     String        = "",
    val totalScore: Int           = 0,
    val breakdown:  List<CategoryScore> = emptyList(),
    val isLoading:  Boolean       = true
)
