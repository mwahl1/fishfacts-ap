// Marshal Wahl
package com.example.livefishfacts.data

import com.example.livefishfacts.model.FishFactsRepository
import com.example.livefishfacts.network.FishFactsApiService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

interface AppContainer {
    val fishFactsRepository: FishFactsRepository
}

class DefaultAppContainer : AppContainer {
    private val baseUrl = "https://douglasjreece.github.io/fish-facts/"

    private val retrofit: Retrofit = Retrofit.Builder()
        .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(baseUrl)
        .build()

    private val retrofitService: FishFactsApiService by lazy {
        retrofit.create(FishFactsApiService::class.java)
    }

    override val fishFactsRepository: FishFactsRepository by lazy {
        NetworkFishFactsRepository(retrofitService)
    }
}