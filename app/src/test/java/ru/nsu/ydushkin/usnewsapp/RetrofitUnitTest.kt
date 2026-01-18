package ru.nsu.ydushkin.usnewsapp

import org.junit.Test

import org.junit.Assert.*

import ru.nsu.ydushkin.usnewsapp.data.remote.RetrofitInstance
import kotlinx.coroutines.runBlocking
import ru.nsu.ydushkin.usnewsapp.data.model.ApiNewsResponse


// Тест на работоспособность ретрофита
class RetrofitUnitTest {
    @Test
    fun testGetNews() = runBlocking {
        val response = RetrofitInstance.newsApi.getTopHeadlines()
        assertNotNull(response)
        assertTrue(response.articles.isNotEmpty())
    }
}
