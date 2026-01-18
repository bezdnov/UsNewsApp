package ru.nsu.ydushkin.usnewsapp.domain.usecase

import ru.nsu.ydushkin.usnewsapp.domain.repository.NewsRepository
import ru.nsu.ydushkin.usnewsapp.domain.model.NewsItem
import javax.inject.Inject

class GetNewsUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(): Result<List<NewsItem>> {
        return repository.getTopNews()
    }

    suspend operator fun invoke(query: String): Result<List<NewsItem>> {
        return if (query.isNotBlank()) {
            repository.searchNews(query)
        } else {
            repository.getTopNews()
        }
    }
}
