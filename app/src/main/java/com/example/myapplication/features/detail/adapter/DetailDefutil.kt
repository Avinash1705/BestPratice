package com.example.myapplication.features.detail.adapter

import android.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import com.example.myapplication.features.search.model.Sprites

class DetailDefutil : DiffUtil.ItemCallback<Sprites>() {
    override fun areItemsTheSame(
        oldItem: Sprites,
        newItem: Sprites
    ): Boolean {
       return oldItem.back_default == newItem.back_default
    }

    override fun areContentsTheSame(
        oldItem: Sprites,
        newItem: Sprites
    ): Boolean {
        return  oldItem == newItem
    }
}