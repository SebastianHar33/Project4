package com.fit2081.assignment3.ui.questionnaire

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.fit2081.assignment3.data.repositories.FoodIntakeRepository
import com.fit2081.assignment3.data.entities.FoodIntake
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel for Questionnaire: loads existing answers, tracks UI state,
 * and saves user inputs back to the Room database.
 */
class QuestionnaireViewModel(
    private val repo: FoodIntakeRepository
): ViewModel() {

    private val _uiState = MutableStateFlow(QuestionnaireUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadSavedAnswers()
    }

    /** Load any previously saved questionnaire answers from the DB. */
    private fun loadSavedAnswers() = viewModelScope.launch {
        _uiState.update { it.copy(isLoading = true) }
        val answers = repo.getForCurrentUser()   // you'll write this in your repo
        if (answers.isNotEmpty()) {
            val cats = answers.filter { it.questionId in _uiState.value.availableCategories }
                .map { it.response }.toSet()
            val persona = answers.find { it.questionId == "Persona" }?.response.orEmpty()
            val meal    = answers.find { it.questionId == "MealTime" }?.response.orEmpty()
            val sleep   = answers.find { it.questionId == "SleepTime"}?.response.orEmpty()
            val wake    = answers.find { it.questionId == "WakeUpTime"}?.response.orEmpty()
            _uiState.update {
                it.copy(
                    isLoading = false,
                    selectedCategories = cats,
                    selectedPersona   = persona,
                    mealTime          = meal,
                    sleepTime         = sleep,
                    wakeUpTime        = wake
                )
            }
        } else {
            _uiState.update { it.copy(isLoading = false) }
        }
    }

    /** Toggle a category checkbox. */
    fun onToggleCategory(cat: String, checked: Boolean) {
        _uiState.update {
            val newSet = if (checked)
                it.selectedCategories + cat
            else
                it.selectedCategories - cat
            it.copy(selectedCategories = newSet)
        }
    }

    /** Select a persona from the dropdown. */
    fun onPersonaSelected(persona: String) {
        _uiState.update { it.copy(selectedPersona = persona) }
    }

    /** Update the meal time string. */
    fun onMealTimeChanged(time: String) {
        _uiState.update { it.copy(mealTime = time) }
    }

    /** Update the sleep time string. */
    fun onSleepTimeChanged(time: String) {
        _uiState.update { it.copy(sleepTime = time) }
    }

    /** Update the wake up time string. */
    fun onWakeTimeChanged(time: String) {
        _uiState.update { it.copy(wakeUpTime = time) }
    }

    /**
     * Save the current selections to the DB, overwriting any previous entries,
     * then invoke onFinished() to navigate away.
     */
    fun save(onFinished: ()->Unit) = viewModelScope.launch {
        try {
            val s = _uiState.value
            repo.deleteAllForCurrentUser()
            val entries = mutableListOf<FoodIntake>().apply {
                s.selectedCategories.forEach { category ->
                    add(
                        FoodIntake(
                            userId     = repo.userId,
                            questionId = category,
                            response   = category
                        )
                    )
                }
                add(
                    FoodIntake(
                        userId     = repo.userId,
                        questionId = "Persona",
                        response   = s.selectedPersona
                    )
                )
                add(
                    FoodIntake(
                        userId = repo.userId,
                        questionId = "MealTime",
                        response = s.mealTime
                    )
                )
                add(
                    FoodIntake(
                        userId = repo.userId,
                        questionId = "SleepTime",
                        response = s.sleepTime
                    )
                )
                add(
                    FoodIntake(
                        userId = repo.userId,
                        questionId = "WakeUpTime",
                        response = s.wakeUpTime
                    )
                )
            }
            repo.insertAll(entries)
            onFinished()
        } catch(e: Exception) {
            _uiState.update { it.copy(error = e.message) }
        }
    }

    companion object {
        /** Factory for creating this ViewModel with its repository. */
        fun provideFactory(repo: FoodIntakeRepository): ViewModelProvider.Factory =
            object: ViewModelProvider.Factory {
                override fun <T: ViewModel> create(modelClass: Class<T>): T =
                    QuestionnaireViewModel(repo) as T
            }
    }
}