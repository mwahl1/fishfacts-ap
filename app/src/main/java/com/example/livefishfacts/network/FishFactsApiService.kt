// Marshal Wahl
package com.example.livefishfacts.network

import com.example.livefishfacts.model.FishFact
import retrofit2.http.GET

interface FishFactsApiService {
    @GET("fish_facts.json")
    suspend fun getFacts(): List<FishFact>
}