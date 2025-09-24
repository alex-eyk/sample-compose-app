@file:OptIn(ExperimentalMaterial3Api::class)

package com.compose.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.ExperimentalMaterial3Api
import com.compose.app.news_list.ui.NewsViewModel
import com.compose.app.news_list.ui.compose.NewsScreen
import com.compose.app.ui.theme.NewsTheme

class MainActivity : ComponentActivity() {
    private val viewModel by viewModels<NewsViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NewsTheme {
                NewsScreen()
            }
        }
    }
}
