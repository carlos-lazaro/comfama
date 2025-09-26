package com.example.comfama.data.remote.api

import com.example.comfama.data.api.BaseApiCall
import com.example.comfama.domain.model.ResponseResource
import com.example.comfama.data.api.source.PokemonApiSource
import com.example.comfama.data.remote.model.PokemonInfoResponse
import com.example.comfama.data.remote.model.PokemonResponse
import com.example.comfama.data.remote.service.PokemonService
import jakarta.inject.Inject

class PokemonApiSourceImpl @Inject constructor(
    private val pokemonService: PokemonService,
) : BaseApiCall(), PokemonApiSource {
    override suspend fun getPokemonList(
        limit: Int,
        offset: Int
    ): ResponseResource<PokemonResponse> {
        return when (val res =
            safeApiCall { pokemonService.getPokemonList(limit = limit, offset = offset) }
        ) {
            is ResponseResource.Error -> ResponseResource.Error(
                errors = res.errors,
                exception = res.exception,
            )

            is ResponseResource.Success<PokemonResponse> -> ResponseResource.Success(
                data = res.data,
            )
        }
    }

    override suspend fun getPokemonInfo(id: String): ResponseResource<PokemonInfoResponse> {
        return when (val res =
            safeApiCall { pokemonService.getPokemonInfo(id = id) }
        ) {
            is ResponseResource.Error -> ResponseResource.Error(
                errors = res.errors,
                exception = res.exception,
            )

            is ResponseResource.Success<PokemonInfoResponse> -> ResponseResource.Success(
                data = res.data,
            )
        }
    }
}
