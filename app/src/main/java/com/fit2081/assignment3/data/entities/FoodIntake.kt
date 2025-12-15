package com.fit2081.assignment3.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * A single questionnaire response from a user.
 *
 * Each instance ties back to a particular user (via User_ID),
 * records which question was asked (questionId), and stores
 * the user’s answer (response). The primary key [id] is
 * auto-generated to uniquely identify each entry in the DB.
 */
@Entity(
    tableName = "food_intake",
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["User_ID"],
            childColumns  = ["User_ID"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [ Index("User_ID") ]
)
data class FoodIntake(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0L,

    /** The ID of the user who provided this answer. */
    @ColumnInfo(name = "User_ID")
    val userId: String,

    /** Identifier for the question (e.g., "Fruits", "SleepTime"). */
    @ColumnInfo(name = "questionId")
    val questionId: String,

    /** The user’s answer or selection. */
    @ColumnInfo(name = "response")
    val response: String
)