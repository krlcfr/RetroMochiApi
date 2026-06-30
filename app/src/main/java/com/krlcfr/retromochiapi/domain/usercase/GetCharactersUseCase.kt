package com.krlcfr.retromochiapi.damain.usercase

import com.krlcfr.retromochiapi.domain.model.Character
import com.krlcfr.retromochiapi.domain.repository.CharacterRepository
import javax.inject.Inject

class GetCharactersUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(name: String): List<Character> {
        return repository.getCharactersByName(name)
    }
}