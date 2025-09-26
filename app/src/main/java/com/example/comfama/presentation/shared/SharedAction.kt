package com.example.comfama.presentation.shared

import com.example.comfama.domain.model.PokemonInfo

sealed interface SharedAction {
    data class AddCartItem(
        val pokemonInfo: PokemonInfo,
        val lat: Double,
        val lon: Double,
    ) : SharedAction

    data class RemoveCartItem(
        val pokemonInfo: PokemonInfo,
    ) : SharedAction
}
