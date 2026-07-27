package com.example.myapplication.features.search.adapter

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.myapplication.core.network.GithubApi
import com.example.myapplication.core.util.NetworkResult
import com.example.myapplication.features.search.model.PokemonModel
import com.example.myapplication.features.search.model.Result
import kotlinx.coroutines.delay

class PokemonPagingSource(private val api: GithubApi) : PagingSource<Int, Result>() {
    override fun getRefreshKey(state: PagingState<Int, Result>): Int? {
       return state.anchorPosition?.let {
            state.closestPageToPosition(it)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(it)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Result> {
        delay(5000)
        return try {
            val offset = params.key ?: 0
            val response = api.getUserRepos(params.loadSize, offset)

            LoadResult.Page(
                response.results,
                prevKey = if (offset == 0) null else offset - params.loadSize,
                nextKey = if (response.results.isEmpty()) null else offset + params.loadSize
            )
        } catch (ex: Exception) {
            LoadResult.Error(ex)
        }
    }

}