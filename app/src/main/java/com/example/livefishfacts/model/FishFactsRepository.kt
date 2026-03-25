package com.example.livefishfacts.model

interface FishFactsRepository {
    suspend fun getFishFacts(): List<FishFact>
}