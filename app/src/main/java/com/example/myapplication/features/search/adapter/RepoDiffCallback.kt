package com.example.myapplication.features.search.adapter

import androidx.recyclerview.widget.DiffUtil
import com.example.myapplication.features.search.model.Repo

class RepoDiffCallback : DiffUtil.ItemCallback<Repo>() {
    override fun areItemsTheSame(
        oldItem: Repo,
        newItem: Repo
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: Repo,
        newItem: Repo
    ): Boolean {
        return oldItem == newItem
    }
}