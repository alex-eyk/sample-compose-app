package com.compose.app.news_list.domain

sealed interface ListItem {
    val key: String
}

data class Header(
    val title: String,
) : ListItem {
    override val key: String = title
}

data class News(
    val id: Int,
    val title: String,
    val subtitle: String,
    val content: String,
    val isFavorite: Boolean = false
) : ListItem {
    override val key: String = id.toString()
}
