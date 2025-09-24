package com.compose.app.news_list.ui

import androidx.compose.runtime.Immutable
import com.compose.app.news_list.domain.ListItem
import com.compose.app.news_list.domain.News

sealed interface NewsUiState {
    data object Loading : NewsUiState

    @Immutable
    data class Content(
        val items: List<ListItem>,
    ) : NewsUiState
}
