package com.krlcfr.retromochiapi.ui.viewmodel

import com.krlcfr.retromochiapi.domain.model.Character

data class CharacterUiState(
    val isLoading: Boolean = false,
    val characters: List<Character> = emptyList(),
    val errorMessage: String? = null
)