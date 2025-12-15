package com.fit2081.assignment3.ui.nutricoach

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.fit2081.assignment3.data.repositories.FruitRepository
import com.fit2081.assignment3.data.repositories.TipRepository
import com.fit2081.assignment3.data.repositories.UserRepository

/**
 * Supplies NutriCoachViewModel with its two required repositories.
 */
class NutriCoachViewModelFactory(
    private val userRepo: UserRepository,
    private val fruitRepo: FruitRepository,
    private val tipRepo: TipRepository,
    private val userId: String
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NutriCoachViewModel::class.java)) {
            return NutriCoachViewModel(userRepo, fruitRepo, tipRepo, userId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}