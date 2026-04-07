package com.example.demo.data.remote

import com.example.demo.data.model.Article

interface ApiService {
    suspend fun getArticleList(): List<Article>
}