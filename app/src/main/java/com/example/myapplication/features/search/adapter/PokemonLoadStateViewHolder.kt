package com.example.myapplication.features.search.adapter

import androidx.core.view.isVisible
import androidx.paging.LoadState
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.ItemLoadingBinding

class PokemonLoadStateViewHolder(
    private val binding: ItemLoadingBinding,
    retry: () -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    init {
        binding.btnRetry.setOnClickListener {
            retry()
        }
    }

    fun bind(loadState: LoadState) {

        binding.progressBar.isVisible =
            loadState is LoadState.Loading

        binding.btnRetry.isVisible =
            loadState is LoadState.Error
    }
}