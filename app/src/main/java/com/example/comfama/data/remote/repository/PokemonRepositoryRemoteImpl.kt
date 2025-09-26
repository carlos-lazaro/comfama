package com.example.comfama.data.remote.repository

import com.example.comfama.data.api.source.PokemonApiSource
import com.example.comfama.data.remote.model.PokemonInfoResponse
import com.example.comfama.data.remote.model.toDomain
import com.example.comfama.domain.model.PokemonInfo
import com.example.comfama.domain.model.PokemonPageData
import com.example.comfama.domain.model.ResponseResource
import com.example.comfama.domain.repository.PokemonRepository
import jakarta.inject.Inject

class PokemonRepositoryRemoteImpl @Inject constructor(
    private val pokemonApiSource: PokemonApiSource,
) : PokemonRepository {
    override suspend fun getPokemonList(
        limit: Int,
        offset: Int
    ): ResponseResource<PokemonPageData> {
        return when (val res = pokemonApiSource.getPokemonList(
            limit = limit,
            offset = offset,
        )) {
            is ResponseResource.Error -> res
            is ResponseResource.Success -> {
                ResponseResource.Success(
                    PokemonPageData(
                        items = res.data.results.toDomain(),
                        hasNextPage = res.data.next != null,
                    )
                )
            }
        }
    }

    override suspend fun getPokemonInfo(id: String): ResponseResource<PokemonInfo> {
        return when (val res: ResponseResource<PokemonInfoResponse> =
            pokemonApiSource.getPokemonInfo(id = id)) {
            is ResponseResource.Error -> res
            is ResponseResource.Success -> {
                ResponseResource.Success(res.data.toDomain())
            }
        }
    }
}
