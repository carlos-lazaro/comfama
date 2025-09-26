package com.example.comfama.data.remote.model

import com.example.comfama.domain.model.PokemonInfo
import com.google.gson.annotations.SerializedName

data class PokemonInfoResponse(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("weight") val price: Int,
    @SerializedName("sprites") val sprites: Sprites,
) {
    data class Sprites(
        @SerializedName("front_default") val image: String,
    )
}

fun PokemonInfoResponse.toDomain() = PokemonInfo(
    id = id,
    price = price,
    image = sprites.image,
    name = name,
)
