package com.example.comfama.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.comfama.domain.model.CartPokemon

@Entity(tableName = "cart_pokemon")
data class CartPokemonEntity(
    @PrimaryKey
    val id: Int,
    val price: Int,
    val image: String,
    val name: String,
    val lat: Double,
    val lon: Double,
)

fun CartPokemonEntity.toDomain() =
    CartPokemon(
        id = id,
        price = price,
        image = image,
        name = name,
        lat = lat,
        lon = lon,
    )

fun List<CartPokemonEntity>.toDomain() = map { it.toDomain() }
