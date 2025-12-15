package com.fit2081.assignment3.data.repositories

import com.fit2081.assignment3.data.daos.UserDao
import com.fit2081.assignment3.data.entities.User

/**
 * Handles all user account operations.
 *
 * Wraps the UserDao to fetch IDs, credentials, profiles,
 * and compute the user’s fruit HEIFA score based on their sex.
 */
class UserRepository(private val dao: UserDao) {
    /** List all known user IDs (for login dropdowns). */
    suspend fun getAllUserIds(): List<String> =
        dao.getAllUserIds()

    /** Fetch every user record (e.g. for admin analytics). */
    suspend fun getAllUsers(): List<User> =
        dao.getAllUsers()

    /** Look up the stored password for [id]. */
    suspend fun getPasswordById(id: String): String? =
        dao.getPasswordById(id)

    /** Look up the stored phone number for [id]. */
    suspend fun getPhoneById(id: String): String? =
        dao.getPhoneById(id)

    /** Update the display name and password for [userId]. */
    suspend fun updateNameAndPassword(userId: String, name: String, password: String) =
        dao.updateNameAndPassword(userId, name, password)

    /** Fetch the full User object for [id], or null if none exists. */
    suspend fun getById(id: String): User? =
        dao.getById(id)

    /**
     * Return the fruit HEIFA score for [userId], choosing
     * the male or female field based on the user’s sex.
     */
    suspend fun getFruitScore(userId: String): Float {
        val user = dao.getById(userId) ?: return 0f
        return if (user.sex.equals("Male", true))
            user.fruitHeifaScoreMale
        else
            user.fruitHeifaScoreFemale
    }
}
