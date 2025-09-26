package com.example.comfama.domain.model

data class PokemonPageData(
    val hasNextPage: Boolean,
    val items: List<Pokemon>,
)

