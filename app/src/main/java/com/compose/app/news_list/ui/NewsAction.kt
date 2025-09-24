package com.compose.app.news_list.ui

sealed interface NewsAction {
    data class ToggleFavorite(
        val id: Int,
    ) : NewsAction
}
