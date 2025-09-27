package ru.skillbranch.sbdelivery.screens.stuff.labstates

import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.ExperimentalComposeUiApi

val todoViewModel = TodoViewModel()

@ExperimentalComposeUiApi
@ExperimentalAnimationApi
@Composable
fun TodoActivityScreen() {
    TodoScreen(
        items = todoViewModel.todoItems,
        currentlyEditing = todoViewModel.currentEditItem,
        // Instead of { todoViewModel.addItem(it) } you can use the Kotlin method
        // reference syntax (it generates a lambda that calls a single method)
        onAddItem = todoViewModel::addItem,
        onRemoveItem = todoViewModel::removeItem,
        onStartEdit = todoViewModel::onEditItemSelected,
        onEditItemChange = todoViewModel::onEditItemChange,
        onEditDone = todoViewModel::onEditDone
    )
}

