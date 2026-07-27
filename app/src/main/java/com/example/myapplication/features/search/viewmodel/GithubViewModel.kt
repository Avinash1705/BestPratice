package com.example.myapplication.features.search.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.core.util.NetworkResult
import com.example.myapplication.features.search.model.DetailPokemonModel
import com.example.myapplication.features.search.model.PokemonModel
import com.example.myapplication.features.search.model.Result
import com.example.myapplication.features.search.repository.GithubRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


//    @HiltViewModel
class GithubViewModel(
    private val repository: GithubRepository
) : ViewModel() {
    private val _repo = MutableStateFlow<NetworkResult<List<Result>>>(NetworkResult.Loading)
    private val _details =
        MutableStateFlow<NetworkResult<DetailPokemonModel>>(NetworkResult.Loading)
    val repos = _repo.asStateFlow()
    val detail = _details.asStateFlow()
//    lateinit  var pokemon : Unit
    //        fun search(a: Int, b: Int) {
//            viewModelScope.launch {
//                _repo.value = NetworkResult.Loading
//                _repo.value = repository.getRepos(a,b)
//            }
//        }

    val pokemon = repository.getRepos()

}