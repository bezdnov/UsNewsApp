package ru.nsu.ydushkin.usnewsapp.domain.repository

import ru.nsu.ydushkin.usnewsapp.domain.model.NewsItem

interface NewsRepository {
    suspend fun getTopNews(): Result<List<NewsItem>>
    suspend fun getNewsById(id: String): Result<NewsItem?>
    suspend fun getWithNewPage(): Result<List<NewsItem>>
    suspend fun searchNews(query: String): Result<List<NewsItem>>
}
