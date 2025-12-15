package com.fit2081.assignment3.ui.home

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fit2081.assignment3.data.AppDatabase
import com.fit2081.assignment3.data.repositories.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/**
 * ViewModel for [HomeScreen], responsible for:
 * 1. Reading the logged-in user ID from SharedPreferences.
 * 2. Fetching the corresponding [User] from the [UserRepository].
 * 3. Computing the total HEIFA score and exposing a [HomeUiState].
 *
 * @param context needed for SharedPreferences and database lookup
 */
class HomeViewModel(context: Context) : ViewModel() {
    private val prefs = context.getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
    private val loggedInUserId = prefs.getString("loggedInUserId","") ?: ""

    // pull in your DAO → repo
    private val repo = UserRepository(AppDatabase.getInstance(context).userDao())

    // initial state shows loading
    private val _uiState = MutableStateFlow(
        HomeUiState(
            isLoading  = true
        )
    )
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        viewModelScope.launch(Dispatchers.IO) {
            // fetch the User entity
            val user = repo.getById(loggedInUserId)
            val score = user?.let {
                if (it.sex.equals("Male", ignoreCase = true))
                    it.heifaTotalScoreMale.roundToInt()
                else
                    it.heifaTotalScoreFemale.roundToInt()
            } ?: 0

            // update UI
            _uiState.update {
                it.copy(
                    userId     = loggedInUserId,
                    name       = user?.name.orEmpty(),
                    totalScore = score,
                    isLoading  = false
                )
            }
        }
    }
}