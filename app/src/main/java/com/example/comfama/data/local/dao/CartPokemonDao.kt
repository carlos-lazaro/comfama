package com.example.comfama.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.comfama.data.local.entity.CartPokemonEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CartPokemonDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(cartPokemonEntity: CartPokemonEntity)

    @Update
    suspend fun update(cartPokemonEntity: CartPokemonEntity)

    @Delete
    suspend fun delete(cartPokemonEntity: CartPokemonEntity)

    @Query("DELETE FROM cart_pokemon WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("SELECT * FROM cart_pokemon")
    fun getAll(): Flow<List<CartPokemonEntity>>
}
