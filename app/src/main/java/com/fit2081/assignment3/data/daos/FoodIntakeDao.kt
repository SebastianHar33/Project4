package com.fit2081.assignment3.data.daos

import androidx.lifecycle.LiveData
import androidx.room.*
import com.fit2081.assignment3.data.entities.FoodIntake
import kotlinx.coroutines.flow.Flow

/**
 * Handles saving and loading a user’s food‐intake answers.
 */
@Dao
interface FoodIntakeDao {

    /**
     * Insert or replace all of these entries in one go.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(entries: List<FoodIntake>)

    /**
     * Keep an eye on this user’s answers. LiveData updates
     * whenever the data changes.
     */
    @Query("SELECT * FROM food_intake WHERE User_ID = :userId")
    fun getForUser(userId: String): LiveData<List<FoodIntake>>

    /**
     * How many answers does this user have?
     */
    @Query("SELECT COUNT(*) FROM food_intake WHERE User_ID = :userId")
    suspend fun countForUser(userId: String): Int

    /**
     * Grab this user’s answers just once—no live updates.
     */
    @Query("SELECT * FROM food_intake WHERE User_ID = :userId")
    suspend fun getForUserOnce(userId: String): List<FoodIntake>

    /**
     * Stream the user’s answers as a Kotlin Flow.
     */
    @Query("SELECT * FROM food_intake WHERE User_ID = :userId")
    fun getForUserFlow(userId: String): Flow<List<FoodIntake>>

    /**
     * Delete every answer this user has submitted.
     */
    @Query("DELETE FROM food_intake WHERE User_ID = :userId")
    suspend fun deleteForUser(userId: String)
}