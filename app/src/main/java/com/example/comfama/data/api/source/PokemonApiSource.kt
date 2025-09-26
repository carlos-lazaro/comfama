package com.example.comfama.data.api.source

import com.example.comfama.domain.model.ResponseResource
import com.example.comfama.data.remote.model.PokemonInfoResponse
import com.example.comfama.data.remote.model.PokemonResponse

interface PokemonApiSource {
    suspend fun getPokemonList(
        limit: Int = 20,
        offset: Int = 0,
    ): ResponseResource<PokemonResponse>

    suspend fun getPokemonInfo(id: String): ResponseResource<PokemonInfoResponse>
}
