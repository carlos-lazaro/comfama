package com.example.comfama.presentation.home

import com.example.comfama.domain.model.HasNextPage
import com.example.comfama.domain.model.PokemonInfo

data class HomeUiState(
    val items: List<PokemonInfo> = emptyList(),
    val page: Int = 0,
    val hasNextPage: HasNextPage = true,
    val isLoadingData: Boolean = false,
)
