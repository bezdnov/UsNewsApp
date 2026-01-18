package ru.nsu.ydushkin.usnewsapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch
import ru.nsu.ydushkin.usnewsapp.data.remote.RetrofitInstance
import ru.nsu.ydushkin.usnewsapp.data.repository.NewsRepositoryImpl
import ru.nsu.ydushkin.usnewsapp.presentation.NewsFeedAdapter

class NewsFeedActivity : AppCompatActivity() {

    private lateinit var adapter: NewsFeedAdapter
    private val repository by lazy {
        NewsRepositoryImpl(RetrofitInstance)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_news_feed)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        loadNewPage()
    }

    private fun setupRecyclerView() {
        val recyclerView = findViewById<RecyclerView>(R.id.newsRecyclerView)

        adapter = NewsFeedAdapter(emptyList()) { newsItem ->
            val intent = Intent(this, ViewNewsActivity::class.java)
            intent.putExtra(ViewNewsActivity.EXTRA_NEWS, newsItem)
            startActivity(intent)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter


        recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)

                val layoutManager = recyclerView.layoutManager as LinearLayoutManager
                val totalItemCount = layoutManager.itemCount

                if (!recyclerView.canScrollVertically(1)) {
                    Log.i("NewsFeedActivity", "Reached the end")
                    loadNewPage()
                }

            }
        })
    }

    // Функция дополнительной подгрузки одной страницы новостей
    private fun loadNewPage() {
        Log.i("NewsFeedActivity", "Loading a new page of news")
        lifecycleScope.launch {
            val result = repository.getWithNewPage()

            result.onSuccess { newsList ->
                adapter.submitList(newsList)
                Log.i("NewsFeedActivity", "Loaded ${newsList.size} news")
            }.onFailure { error ->
                Toast.makeText(
                    this@NewsFeedActivity,
                    error.message ?: "Unknown error",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}