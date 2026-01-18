package ru.nsu.ydushkin.usnewsapp.data.repository

import ru.nsu.ydushkin.usnewsapp.data.model.ApiNewsItem
import ru.nsu.ydushkin.usnewsapp.domain.model.NewsItem
import java.util.UUID

object Mapper {
    fun ApiNewsItem.toNewsItem(): NewsItem {
        return NewsItem(
            id = UUID.randomUUID().toString(),
            title = this.title,
            description = this.description,
            content = this.content,
            url = this.url,
            imageUrl = this.imageUrl,
            publishedAt = this.publishedAt,
            source = this.source.name
        )
    }

    fun List<ApiNewsItem>.toNewsItemList(): List<NewsItem> {
        return this.map { it.toNewsItem() }
    }
}