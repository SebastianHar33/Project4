package com.fit2081.assignment3.ui.nutricoach

import android.content.Context
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fit2081.assignment3.data.AppDatabase
import com.fit2081.assignment3.data.remote.FruityViceApi
import com.fit2081.assignment3.data.remote.GeminiService
import com.fit2081.assignment3.data.repositories.FruitRepository
import com.fit2081.assignment3.data.repositories.TipRepository
import com.fit2081.assignment3.data.repositories.UserRepository

/**
 * Sets up repositories and ViewModel for NutriCoach,
 * then passes state and event handlers into the screen Composable.
 */
@Composable
fun NutriCoachRoute() {
    val ctx = LocalContext.current

    val prefs     = ctx.getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
    val userId    = prefs.getString("loggedInUserId", "") ?: ""
    val userDao   = AppDatabase.getInstance(ctx).userDao()
    val userRepo  = remember { UserRepository(userDao) }

    val fruitService = remember { FruityViceApi.service }
    val fruitRepo    = remember { FruitRepository(fruitService) }
    val tipDao       = AppDatabase.getInstance(ctx).genAiTipDao()
    val tipRepo      = remember { TipRepository(tipDao, GeminiService()) }

    val vm: NutriCoachViewModel = viewModel(
        factory = NutriCoachViewModelFactory(
            userRepo = userRepo,
            fruitRepo = fruitRepo,
            tipRepo   = tipRepo,
            userId    = userId
        )
    )
    val uiState by vm.uiState.collectAsState()

    LaunchedEffect(Unit) {
        vm.loadAllTips()
    }

    NutriCoachScreen(
        uiState           = uiState,
        onFruitNameChange = vm::onFruitNameChange,
        onDetailsClicked  = vm::loadFruitDetails,
        onGenerateTip     = vm::generateMotivationalTip,
        onLoadAllTips     = vm::loadAllTips
    )
}
