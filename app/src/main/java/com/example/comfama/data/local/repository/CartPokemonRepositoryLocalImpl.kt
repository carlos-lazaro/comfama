package com.example.comfama.data.local.repository

import com.example.comfama.data.local.dao.CartPokemonDao
import com.example.comfama.data.local.entity.toDomain
import com.example.comfama.domain.model.CartPokemon
import com.example.comfama.domain.model.toEntity
import com.example.comfama.domain.repository.CartPokemonRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CartPokemonRepositoryLocalImpl @Inject constructor(
    private val cartPokemonDao: CartPokemonDao,
) : CartPokemonRepository {
    override suspend fun insert(cartPokemon: CartPokemon) {
        cartPokemonDao.insert(cartPokemon.toEntity())
    }

    override suspend fun update(cartPokemon: CartPokemon) {
        cartPokemonDao.update(cartPokemon.toEntity())
    }

    override suspend fun delete(cartPokemon: CartPokemon) {
        cartPokemonDao.delete(cartPokemon.toEntity())
    }

    override suspend fun deleteById(id: Int) {
        cartPokemonDao.deleteById(id)
    }

    override fun getAll(): Flow<List<CartPokemon>> {
        return cartPokemonDao.getAll().map { it.toDomain() }
    }
}
