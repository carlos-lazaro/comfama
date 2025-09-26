package com.example.comfama.data.remote.model

import com.example.comfama.domain.model.Pokemon
import com.google.gson.annotations.SerializedName

data class PokemonResourceResponse(
    @SerializedName("name") val name: String,
    @SerializedName("url") val url: String,
)

fun PokemonResourceResponse.toDomain() = Pokemon(
    name = name,
    url = url,
)

fun List<PokemonResourceResponse>.toDomain() = map { it.toDomain() }
