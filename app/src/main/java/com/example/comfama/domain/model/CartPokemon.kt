package com.example.comfama.domain.model

import com.example.comfama.data.local.entity.CartPokemonEntity

data class CartPokemon(
    val id: Int,
    val price: Int,
    val image: String,
    val name: String,
    val lat: Double,
    val lon: Double,
)

fun CartPokemon.toEntity() =
    CartPokemonEntity(
        id = id,
        price = price,
        image = image,
        name = name,
        lat = lat,
        lon = lon,
    )
