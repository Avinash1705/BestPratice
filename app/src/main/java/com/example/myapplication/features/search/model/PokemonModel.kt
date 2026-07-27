package com.example.myapplication.features.search.model

data class PokemonModel(
    val count: Int,
    val next: String,
    val previous: Any,
    val results: List<Result>
)