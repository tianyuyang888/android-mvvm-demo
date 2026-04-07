package com.example.demo.ui.main

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.demo.common.ResultState
import com.example.demo.data.model.Article
import com.example.demo.data.repository.ArticleRepository
import kotlinx.coroutines.launch

class MainViewModel(
    private val repository: ArticleRepository
) : ViewModel() {

    private val _articleListState = MutableLiveData<ResultState<List<Article>>>()
    val articleListState: LiveData<ResultState<List<Article>>> = _articleListState

    fun loadArticles() {
        _articleListState.value = ResultState.Loading

        viewModelScope.launch {
            try {
                val data = repository.getArticleList()
                _articleListState.value = ResultState.Success(data)
            } catch (e: Exception) {
                _articleListState.value = ResultState.Error(e.message ?: "unknown error")
            }
        }
    }
}