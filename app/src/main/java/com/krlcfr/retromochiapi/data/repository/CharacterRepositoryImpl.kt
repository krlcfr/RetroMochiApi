package com.krlcfr.retromochiapi.data.repository

import com.krlcfr.retromochiapi.data.mapper.toDomain
import com.krlcfr.retromochiapi.data.remote.api.CharacterApiService
import com.krlcfr.retromochiapi.domain.model.Character
import com.krlcfr.retromochiapi.domain.repository.CharacterRepository
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val api: CharacterApiService
) : CharacterRepository {
    override suspend fun getCharactersByName(name: String): List<Character> {
        val response = api.getCharacterByName(name)
        return response.map { result ->
            result.toDomain()
        }
    }
}