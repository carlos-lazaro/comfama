package com.example.comfama.domain.service

import com.example.comfama.data.remote.service.PokemonService
import jakarta.inject.Inject

class ApiClient @Inject constructor(
    private val pokemonService: PokemonService,
) {

    companion object {
        private const val PAGING_SIZE = 20
    }
}
