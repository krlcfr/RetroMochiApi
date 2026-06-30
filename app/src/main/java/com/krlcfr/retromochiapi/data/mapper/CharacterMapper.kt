package com.krlcfr.retromochiapi.data.mapper

import com.krlcfr.retromochiapi.data.remote.dto.Result
import com.krlcfr.retromochiapi.domain.model.Character

fun Result.toDomain(): Character {
    return Character(
        name = name,
        role = role,
        species = species,
        location = location,
        description = description,
        image = image,
        url = url
    )
}