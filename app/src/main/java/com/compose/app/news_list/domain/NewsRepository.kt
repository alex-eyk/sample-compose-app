package com.compose.app.news_list.domain

interface NewsRepository {
    suspend fun loadNews(): List<ListItem>
}
