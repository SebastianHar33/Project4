package com.fit2081.assignment3.ui.home

/**
 * UI state for the Home screen.
 *
 * @property userId   the logged-in user's ID
 * @property name     the user's display name
 * @property totalScore calculated total HEIFA score
 * @property maxScore maximum possible score (always 100)
 * @property isLoading whether data is still being fetched
 */
data class HomeUiState(
    val userId: String         = "User",
    val name: String           = "",
    val totalScore: Int        = 0,
    val maxScore: Int          = 100,
    val isLoading: Boolean     = true
)