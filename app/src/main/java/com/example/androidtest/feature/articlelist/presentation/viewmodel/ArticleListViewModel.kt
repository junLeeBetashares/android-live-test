package com.example.androidtest.feature.articlelist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidtest.feature.articlelist.domain.usecase.ArticleListUseCase
import com.example.androidtest.feature.articlelist.presentation.mapper.ArticleToDisplayArticleMapper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ArticleListViewModel(
    private val articleListUseCase: ArticleListUseCase,
    private val mapper: ArticleToDisplayArticleMapper
) : ViewModel() {

    private val _uiState = MutableStateFlow<ArticleListUiState>(ArticleListUiState.Loading)
    val uiState: StateFlow<ArticleListUiState> = _uiState.asStateFlow()

    init {
        loadArticles()
    }

    private fun loadArticles() {
        viewModelScope.launch {
            _uiState.value = ArticleListUiState.Loading

            val result = withContext(Dispatchers.IO) {
                articleListUseCase()
            }

            result.fold(
                onSuccess = { articles ->
                    val displayArticles = mapper.mapToDisplayList(articles)
                    _uiState.value = ArticleListUiState.Success(displayArticles)
                },
                onFailure = { exception ->
                    _uiState.value = ArticleListUiState.Error(
                        exception.message ?: "An unknown error occurred"
                    )
                }
            )
        }
    }
}
