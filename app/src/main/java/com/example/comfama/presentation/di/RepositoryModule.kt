package com.example.comfama.presentation.di

import com.example.comfama.data.api.source.PokemonApiSource
import com.example.comfama.data.local.dao.CartPokemonDao
import com.example.comfama.data.local.repository.CartPokemonRepositoryLocalImpl
import com.example.comfama.data.remote.repository.PokemonRepositoryRemoteImpl
import com.example.comfama.domain.repository.CartPokemonRepository
import com.example.comfama.domain.repository.PokemonRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class RepositoryModule {
    @Provides
    @Singleton
    fun providesPokemonRepository(pokemonApiSource: PokemonApiSource): PokemonRepository =
        PokemonRepositoryRemoteImpl(pokemonApiSource = pokemonApiSource)

    @Provides
    @Singleton
    fun providesCartPokemonRepository(cartPokemonDao: CartPokemonDao): CartPokemonRepository =
        CartPokemonRepositoryLocalImpl(cartPokemonDao = cartPokemonDao)
}
