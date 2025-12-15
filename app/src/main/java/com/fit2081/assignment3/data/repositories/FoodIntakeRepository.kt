package com.fit2081.assignment3.data.repositories

import android.content.Context
import com.fit2081.assignment3.data.daos.FoodIntakeDao
import com.fit2081.assignment3.data.entities.FoodIntake

/**
 * A repository for managing a user’s questionnaire data.
 *
 * Reads the logged-in user ID from SharedPreferences and
 * delegates all CRUD operations on FoodIntake entries to the DAO.
 */
class FoodIntakeRepository(
    private val dao: FoodIntakeDao,
    context: Context
) {
    val userId: String = context.getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        .getString("loggedInUserId", "") ?: ""

    /** Remove every food-intake entry for the current user. */
    suspend fun getForCurrentUser(): List<FoodIntake> =
        dao.getForUserOnce(userId)

    /** Remove every food-intake entry for the current user. */
    suspend fun deleteAllForCurrentUser() =
        dao.deleteForUser(userId)

    /** Insert or replace a batch of food-intake entries. */
    suspend fun insertAll(items: List<FoodIntake>) =
        dao.insertAll(items)
}