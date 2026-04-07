package com.example.demo.data.repository

import com.example.demo.data.model.Article
import com.example.demo.data.remote.ApiService

class ArticleRepository(
    private val apiService: ApiService
) {
    suspend fun getArticleList(): List<Article> {
        return apiService.getArticleList()
    }
}