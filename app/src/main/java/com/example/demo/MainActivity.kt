package com.example.demo

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.demo.common.ResultState
import com.example.demo.data.remote.FakeApiService
import com.example.demo.data.repository.ArticleRepository
import com.example.demo.databinding.ActivityMainBinding
import com.example.demo.ui.detail.DetailActivity
import com.example.demo.ui.main.ArticleAdapter
import com.example.demo.ui.main.MainViewModel
import com.example.demo.ui.main.MainViewModelFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: ArticleAdapter

    private val viewModel: MainViewModel by viewModels {
        MainViewModelFactory(
            ArticleRepository(FakeApiService())
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initRecyclerView()
        observeData()

        binding.swipeRefreshLayout.setOnRefreshListener {
            viewModel.loadArticles()
        }

        viewModel.loadArticles()
    }

    private fun initRecyclerView() {
        adapter = ArticleAdapter { article ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("article", article)
            startActivity(intent)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun observeData() {
        viewModel.articleListState.observe(this) { state ->
            when (state) {
                is ResultState.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                }

                is ResultState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    binding.swipeRefreshLayout.isRefreshing = false
                    adapter.submitList(state.data)
                }

                is ResultState.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.swipeRefreshLayout.isRefreshing = false
                    Toast.makeText(this, state.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}