package com.example.comfama.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.comfama.data.local.dao.CartPokemonDao
import com.example.comfama.data.local.entity.CartPokemonEntity

@Database(
    entities = [CartPokemonEntity::class],
    version = 1,
    exportSchema = true,
)
abstract class Database : RoomDatabase() {
    abstract fun cartPokemonDao(): CartPokemonDao
}
