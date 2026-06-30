package com.krlcfr.retromochiapi.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Character(
    @Json(name = "info")
    val info: Info = Info(),

    @Json(name = "results")
    val results: List<Result>
)