// Marshal Wahl
package com.example.livefishfacts.data

import com.example.livefishfacts.model.FishFact
import com.example.livefishfacts.model.FishFactsRepository
import com.example.livefishfacts.network.FishFactsApiService

class NetworkFishFactsRepository(
    private val fishFactsApiService: FishFactsApiService
) : FishFactsRepository {
    override suspend fun getFishFacts(): List<FishFact> = fishFactsApiService.getFacts()
}