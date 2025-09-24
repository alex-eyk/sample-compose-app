package com.compose.app.news_list.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.compose.app.news_list.data.NewsRepositoryImpl
import com.compose.app.news_list.domain.News
import com.compose.app.news_list.domain.NewsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class NewsViewModel(
    private val repository: NewsRepository = NewsRepositoryImpl()
) : ViewModel() {

    private val _uiState = MutableStateFlow<NewsUiState>(NewsUiState.Loading)
    val uiState: StateFlow<NewsUiState> = _uiState

    init {
        loadNews()
    }

    private fun loadNews() {
        viewModelScope.launch {
            _uiState.value = NewsUiState.Loading
            _uiState.value = NewsUiState.Content(
                items = repository.loadNews(),
            )
        }
    }

    fun handleAction(action: NewsAction) {
        when (action) {
            is NewsAction.ToggleFavorite -> {
                handleToggleFavorite(action.id)
            }
        }
    }

    private fun handleToggleFavorite(newsId: Int) {
        val contentState = _uiState.value as? NewsUiState.Content ?: return
        _uiState.value = contentState.copy(
            items = contentState.items.map {
                if (it is News && it.id == newsId) {
                    it.copy(isFavorite = !it.isFavorite)
                } else {
                    it
                }
            },
        )
    }
}
