package com.example.androidtest.feature.articlelist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidtest.feature.articlelist.domain.repository.ArticleRepository
import com.example.androidtest.feature.articlelist.domain.usecase.ArticleListUseCase
import com.example.androidtest.feature.articlelist.presentation.mapper.ArticleToDisplayArticleMapper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ArticleListViewModel(
    private val articleRepository: ArticleRepository,
    private val articleListUseCase: ArticleListUseCase,
    private val mapper: ArticleToDisplayArticleMapper
) : ViewModel() {

    init {
        loadArticles()
    }

    private fun loadArticles() {
        viewModelScope.launch {
            val result = articleRepository.getArticles()
        }
    }
}
