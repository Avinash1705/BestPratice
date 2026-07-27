package com.example.myapplication

import android.annotation.SuppressLint
import android.content.Intent
import android.content.IntentFilter
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.core.util.FavPokemon.ACTION_FAVORITE
import com.example.myapplication.core.util.NetworkResult
import com.example.myapplication.databinding.ActivityMainBinding
import com.example.myapplication.di.RetrofitModule
import com.example.myapplication.features.OnDetailClickListner
import com.example.myapplication.features.detail.ui.DetailActivity
import com.example.myapplication.features.search.adapter.GithubAdapter
import com.example.myapplication.features.search.adapter.PokemonLoadStateAdapter
import com.example.myapplication.features.search.broadcast.SearchBroadcast
import com.example.myapplication.features.search.model.Result
import com.example.myapplication.features.search.repository.GithubRepository
import com.example.myapplication.features.search.viewmodel.GithubViewModel
import com.example.myapplication.features.search.viewmodel.GithubViewModelFactory
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

//import dagger.hilt.android.AndroidEntryPoint

//@AndroidEntryPoint
class MainActivity : AppCompatActivity() , OnDetailClickListner {

    private lateinit var binding: ActivityMainBinding

    private val repositary = GithubRepository(RetrofitModule.githubApi)

    lateinit var githubAdapter : GithubAdapter
    private var allRepos = emptyList<Result>()
    private lateinit var searchBroadcast: SearchBroadcast
     private val  viewModel: GithubViewModel by viewModels { GithubViewModelFactory(repositary) }
    //Register broadcast receiver

    @RequiresApi(Build.VERSION_CODES.O)
    @SuppressLint("UnspecifiedRegisterReceiverFlag")
    override fun onStart() {
        searchBroadcast = SearchBroadcast()
        registerReceiver(searchBroadcast, IntentFilter(ACTION_FAVORITE))
//        githubAdapter.notifyDataSetChanged()
        super.onStart()
    }

    override fun onDestroy() {
        unregisterReceiver(searchBroadcast)
        super.onDestroy()
    }

    //    private lateinit var progessBar: ProgressBar
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        enableEdgeToEdge()
//        viewModel.search("users")

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

       observeData()
//        viewModel.search()
        githubAdapter = GithubAdapter(this)
        binding.rv.layoutManager = LinearLayoutManager(this)
        binding.rv.adapter = githubAdapter

        binding.rv.adapter = githubAdapter.withLoadStateFooter(
            footer = PokemonLoadStateAdapter {
                githubAdapter.retry()
            }
        )

    }

    private fun observeData(){
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED){
                viewModel.pokemon.collect{
                        githubAdapter.submitData(it)
                }
//                viewModel.pokemon.collect { result->
//                    when(result){
//
//                        is NetworkResult.Loading -> binding.progressBar.isVisible = true
//                        is NetworkResult.Success -> {
//                            binding.progressBar.isVisible = false
//                            allRepos = result.data
//                            githubAdapter.submitList(result.data as List<Result?>?)
//
//                            Toast.makeText(applicationContext, result.data.toString(), Toast.LENGTH_SHORT)
//                        }
//                        is Error ->  Toast.makeText(applicationContext, result.toString(), Toast.LENGTH_SHORT)
//                        else -> {}
//                    }
//                }
            }
        }
    }

    override fun showDetail(url: String) {
        Log.d("rawat", "showDetail: from main${extractPokemonId(url)}")
        //detail

        var intent :Intent =  Intent(this, DetailActivity::class.java)
        intent.putExtra("id",extractPokemonId(url))
        Log.d("idCheck", "onStart: ${extractPokemonId(url)}")
        startActivity(intent)
    }
    fun extractPokemonId(url: String): Int {
        return url
            .trimEnd('/')
            .substringAfterLast('/')
            .toInt()
    }
}