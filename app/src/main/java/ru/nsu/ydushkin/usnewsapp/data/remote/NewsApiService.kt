package ru.nsu.ydushkin.usnewsapp.data.remote


import ru.nsu.ydushkin.usnewsapp.data.model.ApiNewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("top-headlines")
    suspend fun getTopHeadlines(
        @Query("country") country: String = ApiConstants.COUNTRY,
        @Query("pageSize") pageSize: Int = ApiConstants.PAGE_SIZE,
        @Query("apiKey") apiKey: String = ApiConstants.API_KEY
    ): ApiNewsResponse

    @GET("top-headlines")
    suspend fun getHeadlinePage(
        @Query("country") country: String = ApiConstants.COUNTRY,
        @Query("pageSize") pageSize: Int = ApiConstants.PAGE_SIZE,
        @Query("apiKey") apiKey: String = ApiConstants.API_KEY,
        @Query("page") page: Int
    ): ApiNewsResponse

    @GET("everything")
    suspend fun searchNews(
        @Query("q") query: String,
        @Query("pageSize") pageSize: Int = ApiConstants.PAGE_SIZE,
        @Query("apiKey") apiKey: String = ApiConstants.API_KEY
    ): ApiNewsResponse
}