package com.fit2081.assignment3.data.repositories

import com.fit2081.assignment3.data.daos.GenAiTipDao
import com.fit2081.assignment3.data.entities.GenAiTip
import com.fit2081.assignment3.data.remote.GeminiService

/**
 * Manages AI-generated tips, storing them locally after fetching.
 *
 * You can generate a new tip from a prompt, save it to the database,
 * and load all previously generated tips.
 */
class TipRepository(
    private val dao: GenAiTipDao,
    private val gemini: GeminiService
) {
    /** Return every saved GenAiTip, newest first. */
    suspend fun getAll(): List<GenAiTip> =
        dao.getAllTips()

    /** Persist a plain text tip into the database. */
    suspend fun saveTip(text: String) {
        dao.insertTip(GenAiTip(tipText = text))
    }

    /**
     * Generate a new tip by calling Gemini, save it,
     * and return the generated text.
     */
    suspend fun generateAndSave(prompt: String): String {
        val tip = gemini.generateTip(prompt)
        dao.insertTip(GenAiTip(tipText = tip))
        return tip
    }
}