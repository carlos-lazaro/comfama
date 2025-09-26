package com.example.comfama.data.remote.service

import com.example.comfama.data.remote.model.PokemonInfoResponse
import com.example.comfama.data.remote.model.PokemonResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokemonService {
    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("limit") limit: Int = 20,
        @Query("offset") offset: Int = 0,
    ): Response<PokemonResponse>

    @GET("pokemon/{id}/")
    suspend fun getPokemonInfo(@Path("id") id: String): Response<PokemonInfoResponse>
}
