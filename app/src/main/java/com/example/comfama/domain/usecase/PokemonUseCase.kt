package com.example.comfama.domain.usecase

import com.example.comfama.domain.model.ErrorMessage
import com.example.comfama.domain.model.HasNextPage
import com.example.comfama.domain.model.PokemonInfo
import com.example.comfama.domain.model.ResponseResource
import com.example.comfama.domain.repository.PokemonRepository
import jakarta.inject.Inject
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

class PokemonUseCase @Inject constructor(
    private val pokemonRepository: PokemonRepository,
) {
    suspend fun getPokemonPage(page: Int): Triple<ErrorMessage?, List<PokemonInfo>, HasNextPage> {
        val res = pokemonRepository.getPokemonList(
            limit = PAGING_SIZE,
            offset = page * PAGING_SIZE,
        )

        return when (res) {
            is ResponseResource.Error -> {
                Triple(res.exception?.message ?: "An error occurs", emptyList(), true)
            }

            is ResponseResource.Success -> {
                val data = coroutineScope {
                    res.data.items.map { item ->
                        async { pokemonRepository.getPokemonInfo(item.name) }
                    }.awaitAll()
                }

                val successes = data
                    .filterIsInstance<ResponseResource.Success<PokemonInfo>>()
                    .map { it.data }

                Triple(null, successes, res.data.hasNextPage)
            }
        }
    }

    companion object {
        private const val PAGING_SIZE = 20
    }
}
