package com.example.retrofitdemo

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.retrofitdemo.databinding.ActivityMainBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import android.view.View

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var newsAdapter: NewsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()

        loadNews()
    }

    private fun setupRecyclerView() {

        newsAdapter = NewsAdapter()

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = newsAdapter
        }
    }

    private fun loadNews() {
        binding.progressBar.visibility = View.VISIBLE
        RetrofitClient.apiService.getNews(
            apiKey = "pub_5df9b41ab6134f94beae8e8fc60113f5"
        ).enqueue(object : Callback<NewsResponse> {

            override fun onResponse(
                call: Call<NewsResponse>,
                response: Response<NewsResponse>
            ) {
                binding.progressBar.visibility = View.GONE
                Log.d("NEWS_TEST", "RESPONSE OK")

                if (response.isSuccessful) {

                    val articles = response.body()?.results ?: emptyList()

                    Log.d("NEWS_TEST", "SIZE = ${articles.size}")

                    newsAdapter.submitList(articles)
                }
            }

            override fun onFailure(call: Call<NewsResponse>, t: Throwable) {
                binding.progressBar.visibility = View.GONE
                Log.d("NEWS_TEST", "ERROR = ${t.message}")
            }
        })
    }
}