package com.fit2081.assignment3.ui.settings

import android.content.SharedPreferences
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fit2081.assignment3.BuildConfig
import com.fit2081.assignment3.data.repositories.UserRepository
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import com.google.ai.client.generativeai.type.*
import com.google.gson.Gson

/**
 * Manages Settings logic:
 *  1. Loads current user info
 *  2. Shows clinician login dialog and validates key
 *  3. Calculates average HEIFA scores
 *  4. Invokes Gemini AI to find data patterns
 */
class SettingsViewModel(
    private val repo: UserRepository,
    private val prefs: SharedPreferences
) : ViewModel() {
    private val _ui = MutableStateFlow(SettingsUiState())
    val uiState = _ui.asStateFlow()

    private val generativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey    = BuildConfig.API_KEY
    )

    init {
        loadUser()
    }

    /** Fetches the logged-in user from prefs and repo. */
    private fun loadUser() = viewModelScope.launch {
        val uid = prefs.getString("loggedInUserId","") ?: ""
        val u = repo.getById(uid)
        _ui.value = _ui.value.copy(isLoading = false, user = u)
    }

    /** Show the clinician-login dialog. */
    fun onClinicianLoginClick() {
        _ui.update { it.copy(showClinicianLogin = true, clinicianError = null) }
    }

    /** Track clinician-key input. */
    fun onClinicianKeyChange(key: String) {
        _ui.update { it.copy(clinicianKey = key) }
    }

    /** Verify key, compute averages, and reveal dashboard. */
    fun onClinicianSubmit() = viewModelScope.launch {
        if (_ui.value.clinicianKey != "dollar-entry-apples") {
            _ui.update { it.copy(clinicianError = "Invalid key") }
            return@launch
        }

        val all = repo.getAllUsers()
        val maleScores = all.filter { it.sex=="Male" }.map { it.heifaTotalScoreMale }
        val femaleScores = all.filter { it.sex=="Female" }.map { it.heifaTotalScoreFemale }

        _ui.update {
            it.copy(
                showClinicianLogin = false,
                showClinicianDashboard = true,
                isAdmin            = true,
                avgHeifaMale       = maleScores.average().toFloat(),
                avgHeifaFemale     = femaleScores.average().toFloat()
            )
        }
    }

    /** Ask Gemini to spot three interesting patterns in the user dataset. */
    fun onFindDataPatterns() = viewModelScope.launch(Dispatchers.IO) {
        _ui.update { it.copy(isFindingPatterns = true, patternError = null) }
        try {
            val users = repo.getAllUsers()
            val json   = Gson().toJson(users)
            val prompt = buildString {
                appendLine("You are an expert nutrition analyst.  HEIFA = Healthy Eating Index for Australians.")
                appendLine("Here is the dataset (JSON array) of all users with their gender and HEIFA breakdowns:")
                appendLine(json)
                appendLine("Please identify *three* interesting patterns in this data.")
            }
            val resp = generativeModel.generateContent(
                content { text(prompt) }
            ).text.orEmpty()

            val parts = resp.split("\n").filter { it.isNotBlank() }.take(3)
            _ui.update { it.copy(patterns = parts, isFindingPatterns = false) }
        } catch(e: Exception) {
            _ui.update { it.copy(patternError = e.message, isFindingPatterns = false) }
        }
    }

    /** Dismiss the clinician login dialog. */
    fun onClinicianCancel() {
        _ui.update {
            it.copy(
                showClinicianLogin = false,
                clinicianError     = null
            )
        }
    }

    /** Exit the clinician dashboard and return to normal Settings. */
    fun onClinicianDone() {
        _ui.update {
            it.copy(
                isAdmin        = false,
                clinicianKey   = "",
                clinicianError = null
            )
        }
    }
}