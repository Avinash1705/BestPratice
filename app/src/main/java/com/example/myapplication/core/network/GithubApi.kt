package com.example.myapplication.core.network

import com.example.myapplication.features.search.model.Repo
import retrofit2.http.GET
import retrofit2.http.Path

interface GithubApi {

    @GET("users/{username}/repos")
    suspend fun getUserRepos(@Path("username") username :String) :List<Repo>

    //post and path  with body

}