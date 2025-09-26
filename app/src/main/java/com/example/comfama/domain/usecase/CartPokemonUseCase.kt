package com.example.comfama.domain.usecase

import com.example.comfama.domain.model.CartPokemon
import com.example.comfama.domain.repository.CartPokemonRepository
import jakarta.inject.Inject

class CartPokemonUseCase @Inject constructor(
    private val cartPokemonRepository: CartPokemonRepository,
) {
    suspend fun addItem(cartPokemon: CartPokemon) {
        cartPokemonRepository.insert(cartPokemon)
    }

    suspend fun removeItem(cartPokemon: CartPokemon) {
        cartPokemonRepository.delete(cartPokemon)
    }

    suspend fun removeItemById(id: Int) {
        cartPokemonRepository.deleteById(id)
    }

    fun getCart() = cartPokemonRepository.getAll()
}
