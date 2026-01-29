package com.example.androidtest.feature.articlelist.presentation.mapper

import com.example.androidtest.feature.articlelist.domain.model.Article
import com.example.androidtest.feature.articlelist.presentation.model.DisplayArticle
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

class ArticleToDisplayArticleMapper {

    private val inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    private val outputFormatter = DateTimeFormatter.ofPattern("d MMM", Locale.ENGLISH)

    fun mapToDisplay(article: Article): DisplayArticle {
        return DisplayArticle(
            id = article.id,
            displayTitle = article.title,
            displaySubtitle = article.subtitle,
            displayDate = formatDate(article.date)
        )
    }

    fun mapToDisplayList(articles: List<Article>): List<DisplayArticle> {
        return articles.map { mapToDisplay(it) }
    }

    private fun formatDate(date: String): String {
        return try {
            val localDate = LocalDate.parse(date, inputFormatter)
            localDate.format(outputFormatter)
        } catch (e: Exception) {
            date
        }
    }
}
