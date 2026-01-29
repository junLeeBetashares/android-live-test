package com.example.androidtest.feature.articlelist.presentation.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.androidtest.feature.articlelist.data.datasource.RemoteDataSource
import com.example.androidtest.feature.articlelist.data.mapper.ArticleDtoMapper
import com.example.androidtest.feature.articlelist.data.repository.ArticleRepositoryImpl
import com.example.androidtest.feature.articlelist.domain.usecase.ArticleListUseCase
import com.example.androidtest.feature.articlelist.presentation.mapper.ArticleToDisplayArticleMapper
import com.example.androidtest.feature.articlelist.presentation.model.DisplayArticle
import com.example.androidtest.feature.articlelist.presentation.ui.components.ArticleListItem
import com.example.androidtest.feature.articlelist.presentation.viewmodel.ArticleListUiState
import com.example.androidtest.feature.articlelist.presentation.viewmodel.ArticleListViewModel
import com.example.androidtest.ui.theme.AndroidTestTheme

class ArticleListActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val remoteDataSource = RemoteDataSource(applicationContext)
        val dtoMapper = ArticleDtoMapper()
        val repository = ArticleRepositoryImpl(remoteDataSource, dtoMapper)
        val useCase = ArticleListUseCase(repository)
        val displayMapper = ArticleToDisplayArticleMapper()

        setContent {
            AndroidTestTheme {
                val viewModel: ArticleListViewModel = viewModel {
                    ArticleListViewModel(useCase, displayMapper)
                }
                ArticleListScreen(viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArticleListScreen(viewModel: ArticleListViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Articles") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
    }
}

@Composable
fun LoadingContent(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorContent(
    message: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = message,
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
