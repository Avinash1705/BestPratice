package com.example.myapplication.features.search.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapplication.R
import com.example.myapplication.features.OnDetailClickListner
import com.example.myapplication.features.search.model.Result

class GithubAdapter(private val listner: OnDetailClickListner) :
    PagingDataAdapter<Result, GithubAdapter.RepoViewHolder>(RepoDiffCallback()) {
//    private val repoList = mutableListOf<Repo>()

    //    fun submitList(list:List<Repo>){
//        repoList .clear()
//        repoList.addAll(list)
//        notifyDataSetChanged()
//    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RepoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_repo, parent, false)
        return RepoViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: RepoViewHolder,
        position: Int
    ) {
        val repo = getItem(position)
        repo?.let {
            holder.tvRepoName.text = repo.name

            holder.tvRepoName.setOnClickListener {
                listner.showDetail(repo.url)
            }
        }
    }


//    override fun getItemCount(): Int {
//        return  repoList.size
//    }

    class RepoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvRepoName: TextView = itemView.findViewById(R.id.textView2)
//        val ivRepo : ImageView = itemView.findViewById(R.id.iv)
    }

}
//class GithubAdapter(private val listner: OnDetailClickListner) : ListAdapter<Result, GithubAdapter.RepoViewHolder>(RepoDiffCallback()) {
////    private val repoList = mutableListOf<Repo>()
//
//    //    fun submitList(list:List<Repo>){
////        repoList .clear()
////        repoList.addAll(list)
////        notifyDataSetChanged()
////    }
//    override fun onCreateViewHolder(
//        parent: ViewGroup,
//        viewType: Int
//    ): RepoViewHolder {
//        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_repo,parent,false)
//        return RepoViewHolder(view)
//    }
//
//    override fun onBindViewHolder(
//        holder: RepoViewHolder,
//        position: Int
//    ) {
//        val repo =getItem(position)
//        holder.tvRepoName.text = repo.name
//
//        holder.tvRepoName.setOnClickListener {
//            listner.showDetail(repo.url)
//        }
//    }
//
//
////    override fun getItemCount(): Int {
////        return  repoList.size
////    }
//
//    class RepoViewHolder( itemView: View): RecyclerView.ViewHolder(itemView){
//        val tvRepoName : TextView = itemView.findViewById(R.id.textView2)
////        val ivRepo : ImageView = itemView.findViewById(R.id.iv)
//    }
//
//}