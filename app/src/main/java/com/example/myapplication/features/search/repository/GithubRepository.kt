package com.example.myapplication.features.search.repository

import android.util.Log
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.PagingSource
import com.example.myapplication.core.network.GithubApi
import com.example.myapplication.core.util.NetworkResult
import com.example.myapplication.features.search.adapter.PokemonPagingSource
import com.example.myapplication.features.search.model.DetailPokemonModel
import com.example.myapplication.features.search.model.PokemonModel
import com.example.myapplication.features.search.model.Result
import kotlinx.coroutines.flow.Flow

class GithubRepository(private val githubApi: GithubApi) {

    //    suspend fun getRepos(a :Int,b:Int) : NetworkResult<List<Result>> {
//        return  try {
//            val result = githubApi.getUserRepos(a,b)
//            Log.d("rawatt", "getRepos: "+result)
//            NetworkResult.Success(result.results)
//        }
//        catch (ex: Exception){
//            Log.d("rawatt", "getRepos: "+ex.message)
//            NetworkResult.Error(ex.message ?: "Something else")
//        }
//    }
    fun getRepos(): Flow<PagingData<Result>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            )
        ) {
            PokemonPagingSource(githubApi)
        }.flow
    }

}