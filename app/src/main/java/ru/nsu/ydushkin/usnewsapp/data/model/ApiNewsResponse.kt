package ru.nsu.ydushkin.usnewsapp.data.model

import com.google.gson.annotations.SerializedName

// Linking API data to our data
data class ApiNewsResponse(
    @SerializedName("articles") val articles: List<ApiNewsItem>
)

data class ApiNewsItem(
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String?,
    @SerializedName("content") val content: String?,
    @SerializedName("url") val url: String,
    @SerializedName("urlToImage") val imageUrl: String?,
    @SerializedName("publishedAt") val publishedAt: String,
    @SerializedName("source") val source: Source
) {
    data class Source(
        @SerializedName("name") val name: String
    )
}