package com.krlcfr.retromochiapi.domain.repository

import com.krlcfr.retromochiapi.domain.model.Character

interface CharacterRepository {
    suspend fun getCharactersByName(name: String): List<Character>
}