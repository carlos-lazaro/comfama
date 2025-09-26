package com.example.comfama.presentation.cart

import com.example.comfama.domain.model.CartPokemon

sealed interface CartScreenAction {
    data class RemoveItem(val item: CartPokemon) : CartScreenAction
}
