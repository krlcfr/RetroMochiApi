package com.krlcfr.retromochiapi.domain.model

data class Character(
    val name: String,
    val role: String,
    val species: String,
    val location: String,
    val description: String,
    val image: String,
    val url: String
)