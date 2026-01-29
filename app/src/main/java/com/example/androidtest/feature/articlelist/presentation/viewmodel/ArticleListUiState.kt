package com.example.androidtest.feature.articlelist.presentation.viewmodel

import com.example.androidtest.feature.articlelist.presentation.model.DisplayArticle

sealed interface ArticleListUiState {
    data object Loading : ArticleListUiState
    data class Success(val articles: List<DisplayArticle>) : ArticleListUiState
    data class Error(val message: String) : ArticleListUiState
}
