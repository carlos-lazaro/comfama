package com.example.comfama.presentation.di

import android.app.Application
import androidx.room.Room
import com.example.comfama.data.local.Database
import com.example.comfama.data.local.dao.CartPokemonDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class RoomModule {
    @Provides
    @Singleton
    fun provideDatabase(
        application: Application,
    ): Database {
        return Room
            .databaseBuilder(application, Database::class.java, "comfama.db")
            .build()
    }

    @Provides
    @Singleton
    fun provideCartPokemonDao(appDatabase: Database): CartPokemonDao {
        return appDatabase.cartPokemonDao()
    }
}
