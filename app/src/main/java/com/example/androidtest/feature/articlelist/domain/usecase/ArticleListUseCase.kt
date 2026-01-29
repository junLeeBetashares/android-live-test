package com.example.androidtest.feature.articlelist.domain.usecase

import com.example.androidtest.feature.articlelist.domain.model.Article
import com.example.androidtest.feature.articlelist.domain.repository.ArticleRepository

class ArticleListUseCase(
    private val articleRepository: ArticleRepository
) {
    operator fun invoke(): Result<List<Article>> {
        return articleRepository.getArticles()
    }
}
