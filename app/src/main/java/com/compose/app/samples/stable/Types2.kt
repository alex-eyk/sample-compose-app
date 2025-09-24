package com.compose.app.samples.stable

import androidx.compose.runtime.Composable

// ---
// Стабильный ли ScreenState?
// Будет ли функция Screen пропускаемой?

interface ScreenState

@Composable
fun Screen(state: ScreenState) {
    // Content
}

// А если ScreenState из другого модуля?

// ---------

// Стабильный ли Item?
// Будет ли функция ListItem пропускаемой?

abstract class Item {
    var price: Int = 0
}

@Composable
fun ListItem(item: Item) {
    // Content
}

// ---------

// Будет ли функция Contacts пропускаемой?

@Composable
fun Contacts(contacts: List<String>) {
    // Content
}

// ---------

// Будет ли тип данных стабильным?

data class FormItem<T>(
    val type: String,
    val content: T
)

// ---------

// Будет ли тип данных стабильным?

data class Field<T : Any>(
    val type: String,
    val content: T
)

// ---------
