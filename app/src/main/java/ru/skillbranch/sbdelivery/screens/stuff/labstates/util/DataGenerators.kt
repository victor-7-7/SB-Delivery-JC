package ru.skillbranch.sbdelivery.screens.stuff.labstates.util

import ru.skillbranch.sbdelivery.screens.stuff.labstates.TodoIcon
import ru.skillbranch.sbdelivery.screens.stuff.labstates.TodoItem

fun generateRandomTodoItem(): TodoItem {
    val message = listOf(
        "Learn compose",
        "Learn state",
        "Build dynamic UIs",
        "Learn Unidirectional Data Flow",
        "Integrate LiveData",
        "Integrate ViewModel",
        "Remember to savedState!",
        "Build stateless composables",
        "Use state from stateless composables"
    ).random()
    val icon = TodoIcon.entries.toTypedArray().random()
    return TodoItem(message, icon)
}
