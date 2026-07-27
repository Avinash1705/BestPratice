package com.example.myapplication.features.search.adapter

import androidx.recyclerview.widget.DiffUtil
import com.example.myapplication.features.search.model.Result

class RepoDiffCallback : DiffUtil.ItemCallback<Result>() {
    override fun areItemsTheSame(
        oldItem: Result,
        newItem: Result
    ): Boolean {
        return oldItem.name == newItem.name
    }

    override fun areContentsTheSame(
        oldItem: Result,
        newItem: Result
    ): Boolean {
        return oldItem == newItem
    }
}