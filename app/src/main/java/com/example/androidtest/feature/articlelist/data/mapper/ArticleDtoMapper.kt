package com.example.androidtest.feature.articlelist.data.mapper

import com.example.androidtest.feature.articlelist.data.dto.ArticleDto
import com.example.androidtest.feature.articlelist.domain.model.Article

class ArticleDtoMapper {
    fun mapToDomain(dto: ArticleDto): Article {
        return Article(
            id = dto.id,
            title = dto.title,
            subtitle = dto.subtitle,
            date = dto.date
        )
    }

    fun mapToDomainList(dtos: List<ArticleDto>): List<Article> {
        return dtos.map { mapToDomain(it) }
    }
}
