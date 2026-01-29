package com.example.androidtest.feature.articlelist.data.repository

import com.example.androidtest.feature.articlelist.data.datasource.RemoteDataSource
import com.example.androidtest.feature.articlelist.data.mapper.ArticleDtoMapper
import com.example.androidtest.feature.articlelist.domain.model.Article
import com.example.androidtest.feature.articlelist.domain.repository.ArticleRepository

class ArticleRepositoryImpl(
    private val remoteDataSource: RemoteDataSource,
    private val mapper: ArticleDtoMapper
) : ArticleRepository {

    override fun getArticles(): Result<List<Article>> {
        return try {
            val dtos = remoteDataSource.getArticles()
            val articles = mapper.mapToDomainList(dtos)
            Thread.sleep(10000)
            Result.success(articles)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
