package com.example.myapplication.features.search.repository

import com.example.myapplication.core.network.GithubApi
import com.example.myapplication.core.util.NetworkResult
import com.example.myapplication.features.search.model.Repo

class GithubRepository (private val githubApi: GithubApi) {

    suspend fun getRepos(username :String) : NetworkResult<List<Repo>> {
        return  try {
            val result = githubApi.getUserRepos(username)
            NetworkResult.Success(result)
        }
        catch (ex: Exception){
            NetworkResult.Error(ex.message ?: "Something else")
        } as NetworkResult<List<Repo>>
    }
}