package com.example.myapplication.core.network

import com.example.myapplication.features.search.model.DetailPokemonModel
import com.example.myapplication.features.search.model.PokemonModel
import com.example.myapplication.features.search.model.Result
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface GithubApi {

//    @GET("users/{username}/repos")
//    suspend fun getUserRepos(@Path("username") username :String) :List<Repo>
//    https://pokeapi.co/api/v2/pokemon?limit=5&offset=0
    @GET("pokemon")
    suspend fun getUserRepos(@Query("limit" ) limit :Int, @Query("offset") offset : Int): PokemonModel
    //post and path  with body
     @GET("pokemon/{id}")
     suspend fun getDetailPage(@Path("id") id: Int): DetailPokemonModel
}