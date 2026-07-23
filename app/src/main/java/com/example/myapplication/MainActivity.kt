package com.example.myapplication

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.core.network.GithubApi
import com.example.myapplication.core.util.NetworkResult
import com.example.myapplication.databinding.ActivityMainBinding
import com.example.myapplication.di.RetrofitModule
import com.example.myapplication.features.search.adapter.GithubAdapter
import com.example.myapplication.features.search.model.Owner
import com.example.myapplication.features.search.repository.GithubRepository
import com.example.myapplication.features.search.viewmodel.GithubViewModel
import com.example.myapplication.features.search.viewmodel.GithubViewModelFactory
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import kotlin.toString

//import dagger.hilt.android.AndroidEntryPoint

//@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val repositary = GithubRepository(RetrofitModule.githubApi)
    lateinit var githubAdapter : GithubAdapter
     private val  viewModel: GithubViewModel by viewModels { GithubViewModelFactory(repositary) }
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
        viewModel.search("google")
        githubAdapter = GithubAdapter()
        binding.rv.layoutManager = LinearLayoutManager(this)
        binding.rv.adapter = githubAdapter


    }
    private fun observeData(){
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED){
                viewModel.repos.collect { result->
                    when(result){
                        is NetworkResult.Loading -> binding.progressBar.isVisible = true
                        is NetworkResult.Success -> {
                            binding.progressBar.isVisible = false
                            githubAdapter.submitList(result.data)
                            binding.textView.text = "result.data.toString()"
                            Toast.makeText(applicationContext, result.data.toString(), Toast.LENGTH_SHORT)
                        }
                        is Error ->  Toast.makeText(applicationContext, result.toString(), Toast.LENGTH_SHORT)
                        else -> {}
                    }
                }
            }
        }
    }
}