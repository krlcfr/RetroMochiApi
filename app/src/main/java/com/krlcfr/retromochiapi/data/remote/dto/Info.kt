package com.krlcfr.retromochiapi.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Info(
    @Json(name = "count")
    val count: Int = 0,

    @Json(name = "next")
    val next: Any? = null,

    @Json(name = "pages")
    val pages: Int = 1,

    @Json(name = "prev")
    val prev: Any? = null
)