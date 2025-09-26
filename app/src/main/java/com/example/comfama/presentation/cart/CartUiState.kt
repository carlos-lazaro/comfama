package com.example.comfama.presentation.cart

import com.example.comfama.domain.model.CartPokemon

data class CartUiState(
    val items: List<CartPokemon> = emptyList(),
    val total: Int = 0,
)
