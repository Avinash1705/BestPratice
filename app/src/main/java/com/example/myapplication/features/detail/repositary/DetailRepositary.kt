package com.example.myapplication.features.detail.repositary

import android.util.Log
import com.example.myapplication.core.network.GithubApi
import com.example.myapplication.core.util.NetworkResult
import com.example.myapplication.features.search.model.DetailPokemonModel

class DetailRepositary(private val githubApi: GithubApi) {


    //detail
    suspend fun getDetail(id: Int): NetworkResult<DetailPokemonModel>{
        return try {
            val result = githubApi.getDetailPage(id)
            Log.d("rawppp", "getDetail: "+result.sprites.front_default)
            NetworkResult.Success(result)
        }
        catch (ex: Exception){
            NetworkResult.Error(ex.message?:"Detail Page Issue")
        }
    }
}