package com.example.androidtest.feature.articlelist.data.datasource

import android.content.Context
import com.example.androidtest.R
import com.example.androidtest.feature.articlelist.data.dto.ArticleDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.BufferedReader
import java.io.InputStreamReader

class RemoteDataSource(
    private val context: Context
) {
    private val gson = Gson()

    fun getArticles(): List<ArticleDto> {
        val inputStream = context.resources.openRawResource(R.raw.articles)
        val reader = BufferedReader(InputStreamReader(inputStream))
        val jsonString = reader.use { it.readText() }

        val type = object : TypeToken<List<ArticleDto>>() {}.type
        return gson.fromJson(jsonString, type)
    }
}
