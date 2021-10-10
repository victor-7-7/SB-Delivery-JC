/*
 * Copyright (C) 2020 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package ru.skillbranch.sbdelivery.screens.stuff.labstates

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class TodoViewModel {
    // todoItems has type - SnapshotStateList<TodoItem> (an implementation
    // of MutableList that can be observed and snapshot)
    var todoItems = mutableStateListOf<TodoItem>()
        // By specifying private set, we're restricting writes to this state object
        // to a private setter only visible inside the TodoViewModel
        private set

    private var currentEditPosition by mutableStateOf(-1)
    // Whenever a composable calls currentEditItem, it will observe changes
    // to both todoItems and currentEditPosition. If either change, the
    // composable will call the getter again to get the new value
    val currentEditItem: TodoItem?
        get() = todoItems.getOrNull(currentEditPosition)

    fun addItem(item: TodoItem) {
        todoItems.add(item)
    }

    fun removeItem(item: TodoItem) {
        todoItems.remove(item)
        onEditDone() // don't keep the editor open when removing items
    }

    // Если юзер кликнул на айтем, переводим его в режим редактировани
    fun onEditItemSelected(item: TodoItem) {
        currentEditPosition = todoItems.indexOf(item)
    }

    fun onEditDone() {
        currentEditPosition = -1
    }

    fun onEditItemChange(item: TodoItem) {
        // There's some safety checks to make sure the caller isn't trying
        // to write the wrong item into the todoItems
        val currentItem = requireNotNull(currentEditItem)
        require(currentItem.id == item.id) {
            "You can only change an item with the same id as currentEditItem"
        }
        // Задаем для элемента списка отредактированное (новое) значение
        todoItems[currentEditPosition] = item
    }
}
