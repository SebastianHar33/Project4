package com.fit2081.assignment3.ui.questionnaire

/**
 * UI state for the Questionnaire screen.
 *
 * @property isLoading     true while loading saved answers from the DB
 * @property availableCategories the list of possible food categories
 * @property selectedCategories  the currently checked categories
 * @property personas      the static list of persona options
 * @property selectedPersona the chosen persona
 * @property mealTime      selected meal time in "HH:mm"
 * @property sleepTime     selected sleep time in "HH:mm"
 * @property wakeUpTime    selected wake-up time in "HH:mm"
 * @property error         optional error message for save failures
 */
data class QuestionnaireUiState(
    val isLoading: Boolean = true,
    val availableCategories: List<String> = listOf(
        "Fruits","Vegetables","Grains","Red Meat",
        "Seafood","Poultry","Fish","Eggs","Nuts/Seeds"
    ),
    val selectedCategories: Set<String> = emptySet(),
    val personas: List<String> = listOf(
        "Health Devotee","Mindful Eater","Wellness Striver",
        "Balance Seeker","Health Procrastinator","Food Carefree"
    ),
    val selectedPersona: String = "",
    val mealTime: String = "00:00",
    val sleepTime: String = "00:00",
    val wakeUpTime: String = "00:00",
    val error: String? = null
)