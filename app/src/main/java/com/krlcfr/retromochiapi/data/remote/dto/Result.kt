package com.krlcfr.retromochiapi.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Result(
    @Json(name = "id")
    val id: String? = null,
    @Json(name = "name")
    val name: String,
    @Json(name = "role")
    val role: String,
    @Json(name = "species")
    val species: String,
    @Json(name = "location")
    val location: String,
    @Json(name = "description")
    val description: String,
    @Json(name = "image")
    val image: String,
    @Json(name = "url")
    val url: String
)