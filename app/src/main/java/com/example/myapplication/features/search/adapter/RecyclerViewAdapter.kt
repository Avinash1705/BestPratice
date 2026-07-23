package com.example.myapplication.features.search.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.features.search.model.Repo

class GithubAdapter : RecyclerView.Adapter<GithubAdapter.RepoViewHolder>() {
    private val repoList = mutableListOf<Repo>()

    fun submitList(list:List<Repo>){
        repoList .clear()
        repoList.addAll(list)
        notifyDataSetChanged()
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RepoViewHolder {
       val view = LayoutInflater.from(parent.context).inflate(R.layout.item_repo,parent,false)
        return RepoViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: RepoViewHolder,
        position: Int
    ) {
        val repo = repoList[position]
        holder.tvRepoName.text = repo.name
    }

    override fun getItemCount(): Int {
        return  repoList.size
    }

    class RepoViewHolder( itemView: View): RecyclerView.ViewHolder(itemView){
        val tvRepoName : TextView = itemView.findViewById(R.id.textView2)
    }

}