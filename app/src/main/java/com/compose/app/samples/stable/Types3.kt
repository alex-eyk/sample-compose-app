package com.compose.app.samples.stable

import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State

// Будет ли функция SomeText пропускаемой?

@Composable
fun SomeText(text: State<String>) {
    Text(text = text.value)
}

// Будет ли функция SomeEditableText пропускаемой?

@Composable
fun SomeEditableText(text: MutableState<String>) {
    TextField(
        value = text.value,
        onValueChange = {
            text.value = it
        },
    )
}
