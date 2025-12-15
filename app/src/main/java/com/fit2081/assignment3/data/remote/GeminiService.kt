package com.fit2081.assignment3.data.remote

import com.fit2081.assignment3.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

/**
 * A simple HTTP client to call Google’s Gemini model for text generation.
 *
 * Builds the JSON payload
 * and returns the generated text or throws an exception on failure.
 */
class GeminiService {
    private val client = OkHttpClient()

    /**
     * Sends a prompt to the Gemini API and returns the first generated response.
     *
     * @param prompt The text prompt to send to the model.
     * @throws Exception if the HTTP call fails or the response code is not 2xx.
     * @return The model’s generated text.
     */
    suspend fun generateTip(prompt: String): String = withContext(Dispatchers.IO) {
        val json = """
          {
            "prompt": { "text": ${JSONObject.quote(prompt)} },
            "temperature": 0.9
          }
        """.trimIndent()

        val req = Request.Builder()
            .url("https://generativelanguage.googleapis.com/v1beta2/models/text-bison-001:generateText?key=${BuildConfig.API_KEY}")
            .post(json.toRequestBody("application/json; charset=utf-8".toMediaType()))
            .build()

        client.newCall(req).execute().use { resp ->
            if (!resp.isSuccessful) throw Exception("Gemini error ${resp.code}")
            val body = resp.body!!.string()
            JSONObject(body)
                .getJSONArray("candidates")
                .getJSONObject(0)
                .getString("output")
        }
    }
}