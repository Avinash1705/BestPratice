package com.example.myapplication.features.detail.ui

import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.myapplication.R
import com.example.myapplication.core.util.FavPokemon.ACTION_FAVORITE
import com.example.myapplication.core.util.NetworkResult
import com.example.myapplication.databinding.ActivityDetailBinding
import com.example.myapplication.databinding.ActivityMainBinding
import com.example.myapplication.di.RetrofitModule
//import com.example.myapplication.features.detail.adapter.DetailRecyclerView
import com.example.myapplication.features.detail.repositary.DetailRepositary
import com.example.myapplication.features.detail.viewmodel.DetailViewModel
import com.example.myapplication.features.detail.viewmodel.DetailViewModelFactory
import com.example.myapplication.features.search.adapter.GithubAdapter
import com.example.myapplication.features.search.broadcast.SearchBroadcast
import com.example.myapplication.features.search.model.Sprites
import com.example.myapplication.features.search.model.StatXX
import kotlinx.coroutines.launch
import kotlin.getValue

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding
    private lateinit var detailRepoList: Sprites
     var userId :Int = 0;


    //    private lateinit var detailRecyclerView: DetailRecyclerView
    private val detailRepo = DetailRepositary(RetrofitModule.githubApi)
    private val detailViewModel: DetailViewModel by viewModels { DetailViewModelFactory(detailRepo) }
    override fun onStart() {

//        Log.d("idCheck", "onStart: $userId")
        super.onStart()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        observeDetailData()
        userId  = intent.getIntExtra("id",0)
        detailViewModel.detailPage(userId)

        binding.fav.setOnClickListener {
           //inform
            val intent = Intent(ACTION_FAVORITE)
            sendBroadcast(intent)
        }
    }

    fun observeDetailData() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                detailViewModel.detail.collect { result ->
                    when (result) {
                        is NetworkResult.Loading -> binding.progressBar.isVisible = true
                        is NetworkResult.Success -> {
                            binding.progressBar.isVisible = false
                            detailRepoList = result.data.sprites
                            Log.d("rawppp", "observeDetailData: " + detailRepoList.toString())
                            binding.tvDetail.text = detailRepoList.back_default
                            Glide.with(this@DetailActivity)
                                .load(detailRepoList.front_default)
                                .into(binding.ivDetail)
                            Toast.makeText(
                                applicationContext,
                                result.data.toString(),
                                Toast.LENGTH_SHORT
                            )
                        }

                        is NetworkResult.Error -> Toast.makeText(
                            applicationContext,
                            result.toString(),
                            Toast.LENGTH_SHORT
                        )

                        else -> {

                        }
                    }
                }
            }
        }
    }
}