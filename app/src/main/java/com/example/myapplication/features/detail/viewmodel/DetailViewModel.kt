package com.example.myapplication.features.detail.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.core.util.NetworkResult
import com.example.myapplication.features.detail.repositary.DetailRepositary
import com.example.myapplication.features.search.model.DetailPokemonModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class DetailViewModel(private val detailRepositary: DetailRepositary) : ViewModel(){

    private val _details = MutableStateFlow<NetworkResult<DetailPokemonModel>>(NetworkResult.Loading)
    val detail = _details.asSharedFlow()

    //detail
    fun detailPage(id:Int){
        viewModelScope.launch {
            _details.value = NetworkResult.Loading
            _details.value = detailRepositary.getDetail(id)
        }
    }
}