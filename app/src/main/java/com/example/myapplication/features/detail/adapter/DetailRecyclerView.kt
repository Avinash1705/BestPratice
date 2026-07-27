//package com.example.myapplication.features.detail.adapter
//
//import android.view.LayoutInflater
//import android.view.View
//import android.view.ViewGroup
//import android.widget.ImageView
//import android.widget.TextView
//import androidx.recyclerview.widget.ListAdapter
//import androidx.recyclerview.widget.RecyclerView
//import com.example.myapplication.R
//import com.example.myapplication.features.search.model.Sprites
//
//class DetailRecyclerView : ListAdapter<Sprites, DetailRecyclerView.CustomViewHolder>(DetailDefutil()) {
//    override fun onCreateViewHolder(
//        parent: ViewGroup,
//        viewType: Int
//    ): CustomViewHolder {
//      val view = LayoutInflater.from(parent.context).inflate(R.layout.item_repo,parent,false)
//        return CustomViewHolder(view)
//    }
//
//    override fun onBindViewHolder(
//        holder: CustomViewHolder,
//        position: Int
//    ) {
//        val current = getItem(position)
//        holder.tvRepoName.text = current.back_default
//    }
//
//    class CustomViewHolder(itemView : View): RecyclerView.ViewHolder(itemView){
//        val tvRepoName : TextView = itemView.findViewById(R.id.textView2)
//        val ivRepo : ImageView = itemView.findViewById(R.id.iv)
//    }
//
//}