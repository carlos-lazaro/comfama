package com.example.comfama.presentation.di

import com.example.comfama.data.api.source.PokemonApiSource
import com.example.comfama.data.remote.api.PokemonApiSourceImpl
import com.example.comfama.data.remote.service.PokemonService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ApiSourceModule {
    @Provides
    @Singleton
    fun providesOkHttpClient(pokemonService: PokemonService): PokemonApiSource =
        PokemonApiSourceImpl(
            pokemonService = pokemonService,
        )
}
