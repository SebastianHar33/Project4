package com.fit2081.assignment3.data.remote

import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Represents nutrition details for a fruit returned by the FruityVice API.
 *
 * @property name The common name of the fruit.
 * @property family The botanical family classification of the fruit.
 * @property nutritions A breakdown of key nutritional values.
 */
data class FruitInfo(
    val name: String,
    val family: String,
    val nutritions: Nutrition
)

/**
 * Nutrition facts for a fruit.
 *
 * @property calories Energy value in kilocalories.
 * @property fat Total fat content in grams.
 * @property sugar Total sugar content in grams.
 * @property carbohydrates Total carbohydrate content in grams.
 * @property protein Protein content in grams.
 */
data class Nutrition(
    val calories: Int,
    val fat: Float,
    val sugar: Float,
    val carbohydrates: Float,
    val protein: Float
)

/**
 * Defines Retrofit endpoints for fetching fruit data from FruityVice.
 *
 * Use [getFruit] to retrieve details about a specific fruit by name.
 */
interface FruityViceApi {
    /**
     * Fetches fruit details.
     *
     * @param name The fruit’s name (case-insensitive).
     * @return A [FruitInfo] object containing name, family, and nutrition.
     */
    @GET("api/fruit/{name}")
    suspend fun getFruit(@Path("name") name: String): FruitInfo

    companion object {
        /** Retrofit instance preconfigured for FruityVice base URL. */
        val retrofit = retrofit2.Retrofit.Builder()
            .baseUrl("https://www.fruityvice.com/")
            .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
            .build()

        /** Singleton service to call the FruityVice API. */
        val service: FruityViceApi = retrofit.create(FruityViceApi::class.java)
    }
}