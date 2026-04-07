package com.example.demo.data.model

import java.io.Serializable

data class Article(
    val id: Int,
    val title: String,
    val summary: String,
    val content: String,
    val author: String,
    val publishTime: String
) : Serializable