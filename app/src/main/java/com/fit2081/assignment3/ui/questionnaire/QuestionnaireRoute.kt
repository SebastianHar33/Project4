package com.fit2081.assignment3.ui.questionnaire

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fit2081.assignment3.data.AppDatabase
import com.fit2081.assignment3.data.repositories.FoodIntakeRepository

/**
 * Binds the ViewModel to the QuestionnaireScreen.
 *
 * Retrieves the DAO and repository, observes uiState, and wires up
 * the callbacks (toggle, time change, save) for the screen.
 *
 * @param onDone callback invoked when the user has saved their answers.
 */
@Composable
fun QuestionnaireRoute(onDone: ()->Unit) {
    val ctx = LocalContext.current
    val dao = AppDatabase.getInstance(ctx).foodIntakeDao()
    val repo = FoodIntakeRepository(dao, ctx)
    val vm: QuestionnaireViewModel =
        viewModel(factory = QuestionnaireViewModel.provideFactory(repo))

    val uiState by vm.uiState.collectAsState()

    QuestionnaireScreen(
        uiState                 = uiState,
        onToggleCategory        = vm::onToggleCategory,
        onPersonaSelected       = vm::onPersonaSelected,
        onMealTimeChanged       = vm::onMealTimeChanged,
        onSleepTimeChanged      = vm::onSleepTimeChanged,
        onWakeUpTimeChanged       = vm::onWakeTimeChanged,
        onSave                  = { vm.save(onDone) }
    )
}