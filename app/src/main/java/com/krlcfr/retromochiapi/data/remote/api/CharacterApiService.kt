package com.krlcfr.retromochiapi.data.remote.api

import com.krlcfr.retromochiapi.data.remote.dto.Result
import retrofit2.http.GET
import retrofit2.http.Query

interface CharacterApiService {

    @GET("Characters")
    suspend fun getCharacterByName(
        @Query("name") name: String
    ): List<Result>
}