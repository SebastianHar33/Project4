package com.fit2081.assignment3.data.daos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.fit2081.assignment3.data.entities.GenAiTip

/**
 * A simple DAO to keep track of the AI tips we've shown the user.
 */
@Dao
interface GenAiTipDao {

    /**
     * Save a new tip to the database. If it already exists (same primary key),
     * replace the old one.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTip(tip: GenAiTip)

    /**
     * Fetch every tip we've ever stored, sorted so the newest ones come first.
     */
    @Query("SELECT * FROM genai_tips ORDER BY id DESC")
    suspend fun getAllTips(): List<GenAiTip>
}