package com.example.comfama.domain.repository

import com.example.comfama.domain.model.PokemonInfo
import com.example.comfama.domain.model.PokemonPageData
import com.example.comfama.domain.model.ResponseResource

interface PokemonRepository {
    suspend fun getPokemonList(limit: Int, offset: Int): ResponseResource<PokemonPageData>
    suspend fun getPokemonInfo(id: String): ResponseResource<PokemonInfo>
}
