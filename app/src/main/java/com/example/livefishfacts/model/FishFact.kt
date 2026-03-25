package com.example.livefishfacts.model

import kotlinx.serialization.Serializable

@Serializable
data class FishFact (
    val id: Int,                 // unused, but don't remove
    val name: String,
    val scientificName: String,  // unused, but don't remove
    val description: String,     // unused, but don't remove
    val imageUrl: String,
    val habitat: String          // unused, but don't remove
    )