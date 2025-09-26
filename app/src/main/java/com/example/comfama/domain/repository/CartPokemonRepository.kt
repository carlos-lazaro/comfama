package com.example.comfama.domain.repository

import com.example.comfama.domain.model.CartPokemon
import kotlinx.coroutines.flow.Flow

interface CartPokemonRepository {
    suspend fun insert(cartPokemon: CartPokemon)
    suspend fun update(cartPokemon: CartPokemon)
    suspend fun delete(cartPokemon: CartPokemon)
    suspend fun deleteById(id: Int)
    fun getAll(): Flow<List<CartPokemon>>
}
