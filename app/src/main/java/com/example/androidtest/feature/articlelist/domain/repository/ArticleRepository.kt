package com.example.androidtest.feature.articlelist.domain.repository

import com.example.androidtest.feature.articlelist.domain.model.Article

interface ArticleRepository {
    fun getArticles(): Result<List<Article>>
}
