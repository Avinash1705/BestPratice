package com.example.myapplication.features.search.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.core.util.NetworkResult
import com.example.myapplication.features.search.model.Repo
import com.example.myapplication.features.search.repository.GithubRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


//    @HiltViewModel
    class GithubViewModel (
        private val repository: GithubRepository
    ) : ViewModel() {
        private val _repo = MutableStateFlow<NetworkResult<List<Repo>>>(NetworkResult.Loading)
        val repos = _repo.asStateFlow()

        fun search(username: String) {
            viewModelScope.launch {
                _repo.value = NetworkResult.Loading
                _repo.value = repository.getRepos(username)
            }
        }
    }