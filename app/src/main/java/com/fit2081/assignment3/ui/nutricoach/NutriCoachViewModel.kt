package com.fit2081.assignment3.ui.nutricoach

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fit2081.assignment3.BuildConfig
import com.fit2081.assignment3.data.repositories.FruitRepository
import com.fit2081.assignment3.data.repositories.TipRepository
import com.fit2081.assignment3.data.repositories.UserRepository
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Business logic for NutriCoach.
 *
 * - Loads fruit details via FruitRepository.
 * - Generates and stores AI tips via TipRepository.
 * - Exposes UiState as an immutable flow.
 */
class NutriCoachViewModel(
    private val userRepo: UserRepository,
    private val fruitRepo: FruitRepository,
    private val tipRepo: TipRepository,
    private val userId: String
) : ViewModel() {
    init {
        loadAllTips()
    }

    private val _uiState = MutableStateFlow(NutriCoachUiState(userId = userId))
    val uiState: StateFlow<NutriCoachUiState> = _uiState.asStateFlow()

    private val OPTIMAL_FRUIT_SCORE = 10f

    init {
        viewModelScope.launch {
            val score     = userRepo.getFruitScore(userId)
            val showFruit = score < OPTIMAL_FRUIT_SCORE
            _uiState.update {
                it.copy(
                    fruitScore       = score,
                    showFruitSection = showFruit
                )
            }
        }
        loadAllTips()
    }

    fun onFruitNameChange(name: String) = _uiState.update {
        it.copy(fruitName = name)
    }

    fun loadFruitDetails() {
        _uiState.update { it.copy(
            fruitInfo  = null,
            fruitError = null,
        ) }
        viewModelScope.launch {
            try {
                val info = fruitRepo.getFruit(_uiState.value.fruitName)
                _uiState.update { it.copy(
                    fruitInfo  = info,
                    fruitError = null
                ) }
            } catch (e: Exception) {
                _uiState.update { it.copy(
                    fruitError = "Not found",
                    fruitInfo  = null
                ) }
            }
        }
    }
    private val generativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey    = BuildConfig.API_KEY
    )

    fun generateMotivationalTip() {
        _uiState.update { it.copy(isGenerating = true, error = null) }

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = generativeModel.generateContent(
                    content { text("Generate a short encouraging message to help someone improve their fruit intake.") }
                )
                val tip = response.text.orEmpty()
                tipRepo.saveTip(tip)

                val history = tipRepo.getAll()

                _uiState.update {
                    it.copy(
                        aiTip        = tip,
                        allTips      = history,
                        isGenerating = false,
                        error        = null
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        error        = e.message,
                        isGenerating = false
                    )
                }
            }
        }
    }

    fun loadAllTips() = viewModelScope.launch {
        val tips = tipRepo.getAll()
        _uiState.update { it.copy(allTips = tips) }
    }
}