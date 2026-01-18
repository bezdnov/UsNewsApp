package ru.nsu.ydushkin.usnewsapp.data.repository

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import ru.nsu.ydushkin.usnewsapp.data.remote.RetrofitInstance
import ru.nsu.ydushkin.usnewsapp.data.repository.Mapper.toNewsItemList
import ru.nsu.ydushkin.usnewsapp.domain.model.NewsItem
import ru.nsu.ydushkin.usnewsapp.domain.repository.NewsRepository
import java.io.IOException
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(
    private val retrofitInstance: RetrofitInstance
) : NewsRepository {

    private var savedNews = emptyList<NewsItem>()
    private var lastPage = 0

    override suspend fun getTopNews(): Result<List<NewsItem>> = withContext(Dispatchers.IO) {
        return@withContext try {
            val response = retrofitInstance.newsApi.getTopHeadlines()
            if (response.articles.isNotEmpty()) {
                Result.success(response.articles.toNewsItemList())
            } else {
                Result.failure(Exception("No news found"))
            }
        } catch (e: IOException) {
            Result.failure(Exception("Network error: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("API error: ${e.message}"))
        }
    }

    override suspend fun getWithNewPage(): Result<List<NewsItem>> = withContext(Dispatchers.IO) {
        return@withContext try {
            val response = retrofitInstance.newsApi.getHeadlinePage(page=lastPage)

            if (response.articles.isNotEmpty()) {
                val newNews = response.articles.toNewsItemList()
                savedNews += newNews
                lastPage++
                Log.i("NewsRepositoryImpl", "Loaded page $lastPage")
                Result.success(savedNews)
            } else {
                Log.i("NewsRepositoryImpl", "The end of all news")
                Result.success(savedNews)
            }
        } catch (e: IOException) {
            Result.failure(Exception("Network error: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("Other kind of error: ${e.message}"))
        }
    }

    override suspend fun searchNews(query: String): Result<List<NewsItem>> = withContext(Dispatchers.IO) {
        return@withContext try {
            val response = retrofitInstance.newsApi.searchNews(query)
            if (response.articles.isNotEmpty()) {
                Result.success(response.articles.toNewsItemList())
            } else {
                Result.failure(Exception("No news found for: $query"))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Search error: ${e.message}"))
        }
    }

    override suspend fun getNewsById(id: String): Result<NewsItem?> {
        return Result.success(null) // Заглушка
    }
}