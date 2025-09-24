@file:OptIn(ExperimentalMaterial3Api::class)

package com.compose.app.news_list.ui.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.compose.app.news_list.domain.Header
import com.compose.app.news_list.domain.News
import com.compose.app.news_list.ui.NewsAction
import com.compose.app.news_list.ui.NewsUiState
import com.compose.app.news_list.ui.NewsViewModel

@Composable
fun NewsScreen(
    // ! unstable param
    viewModel: NewsViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Новости") }
            )
        },
        modifier = Modifier
            .fillMaxSize(),
    ) { padding ->
        ScreenContent(
            state = state,
            onAction = remember {
                {
                    viewModel.handleAction(it)
                }
            },
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        )
    }
}

@Composable
private fun ScreenContent(
    state: NewsUiState,
    onAction: (NewsAction) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier) {
        when (state) {
            is NewsUiState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier
                        .align(Alignment.Center),
                )
            }

            is NewsUiState.Content -> {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp),
                ) {
                    items(
                        items = state.items,
                        key = { it.key },
                        contentType = { it::class.simpleName }
                    ) { item ->
                        when (item) {
                            is Header -> {
                                NewsHeader(title = item.title)
                            }

                            is News -> {
                                NewsCard(
                                    news = item,
                                    onFavoriteClick = {
                                        onAction(NewsAction.ToggleFavorite(it))
                                    },
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
