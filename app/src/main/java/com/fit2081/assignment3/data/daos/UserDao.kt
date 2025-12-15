package com.fit2081.assignment3.data.daos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.fit2081.assignment3.data.entities.User

/**
 * DAO for user account operations.
 *
 * Handles reading and writing user credentials and profile info.
 */
@Dao
interface UserDao {

    /**
     * Seed the database with a list of users.
     * Ignores any that already exist (based on primary key).
     */
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(users: List<User>)

    /**
     * Get the ID strings of every user in the system.
     * Useful for populating dropdowns or autocomplete lists.
     */
    @Query("SELECT User_ID FROM users")
    suspend fun getAllUserIds(): List<String>

    /**
     * Look up the stored phone number for a given user ID.
     * Returns null if no match is found.
     */
    @Query("SELECT PhoneNumber FROM users WHERE User_ID = :userId")
    suspend fun getPhoneById(userId: String): String?

    /**
     * Fetch the hashed (or plain) password for a given user ID.
     * Returns null if the user doesn’t exist or has no password set.
     */
    @Query("SELECT Password FROM users WHERE User_ID = :userId")
    suspend fun getPasswordById(userId: String): String?

    /**
     * Retrieve the full User record for a given ID.
     * Includes all fields like name, sex, scores, etc.
     */
    @Query("SELECT * FROM users WHERE User_ID = :userId")
    suspend fun getById(userId: String): User?

    /**
     * Update a user’s display name and password in one go.
     * Assumes the user ID already exists.
     */
    @Query("""UPDATE users SET Name = :name, Password = :password WHERE User_ID = :userId """)
    suspend fun updateNameAndPassword(userId: String, name: String, password: String)

    /**
     * Fetch every user record. Typically used for admin or reporting screens.
     */
    @Query("SELECT * FROM users")
    suspend fun getAllUsers(): List<User>
}
