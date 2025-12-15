package com.fit2081.assignment3.util

import android.content.Context

/**
 * Loads the bundled “users.csv” file from the app’s assets and
 * builds a lookup table of user IDs to their raw CSV row.
 *
 * - Skips the first line (header)
 * - Ignores any blank lines
 * - Splits each line on commas and trims out the User_ID at index 1
 */
fun loadUserCsv(context: Context): Map<String, String> {
    val data = mutableMapOf<String, String>()
    context.assets.open("users.csv").bufferedReader().useLines { lines ->
        lines.drop(1).forEach { line ->
            if (line.isNotBlank()) {
                val cols = line.split(",")
                val id   = cols[1].trim()
                data[id] = line
            }
        }
    }
    return data
}