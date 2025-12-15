package com.fit2081.assignment3.data.repositories

import com.fit2081.assignment3.data.remote.FruitInfo
import com.fit2081.assignment3.data.remote.FruityViceApi

/**
 * A simple wrapper around the FruityVice API.
 *
 * Fetches nutrition facts for a given fruit name
 * or throws an exception on network or parsing errors.
 */
class FruitRepository(private val api: FruityViceApi) {
    /** Retrieve FruitInfo for [name] from the remote API. */
    suspend fun getFruit(name: String): FruitInfo =
        api.getFruit(name)
}
