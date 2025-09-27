package ru.skillbranch.sbdelivery.screens.stuff

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// https://developer.android.com/codelabs/jetpack-compose-basics#0

// You'd like to reuse the Main Composable function in different places
// since it defines top-level configuration that can be used elsewhere.
// When using a Composable function as a parameter you must write
// annotation beside parentheses -> @Composable()
@Composable
fun BasicsMain(content: @Composable () -> Unit) {
    // The components nested inside Surface will be drawn on top of that
    // background color (unless specified otherwise by another Surface)
    Surface(color = Color.Blue) {
        content()
    }
}

// List(100) { "Hello Android #$it" } - Creates a new read-only list with the
// specified size, where each element is calculated by calling the specified init function.
// Here $it represents the list index
@Composable
fun BasicsContent(names: List<String> = List(100) { "Hello Android #$it !" }) {
    val counterState = remember { mutableIntStateOf(0) }
    // You can think of this as if UI elements are emitted
    // by calling the composable functions
    Column(modifier = Modifier.fillMaxHeight()) {
        NameList(names, Modifier.weight(1f))
        // Counter is hoisting its state (композбл-функция Counter поднимает свой стейт)
        Counter(
            // State hoisting is the way to make internal state controllable by the
            // function that called it. You do so by exposing the state through a
            // parameter of the controlled composable function and instantiating it
            // externally from the controlling composable. State that is not interesting
            // to a composable caller should be internal.
            // The source of truth belongs to whoever creates and controls that state.
            count = counterState.intValue,
            updateCount = { newCount ->
                counterState.intValue = newCount
            }
        // Юзер кликает по кнопке в Counter и срабатывает лябда из параметра
        // updateCount. Она обновляет counterState. Это в свою очередь заставляет
        // движок снова вызвать функуцию Counter с новым значением count
        )
    }
}

@Composable
fun NameList(names: List<String>, modifier: Modifier = Modifier) {
    // To display a scrollable column we use a LazyColumn.
    // LazyColumn renders only the visible items on screen,
    // allowing performance gains when rendering a big list.
    // It is equivalent to RecyclerView in Android Views
    LazyColumn(modifier = modifier) {
        items(names) {name ->
            Greeting(name = name)
            HorizontalDivider(Modifier, DividerDefaults.Thickness, color = Color.Black)
        }
    }
}

@Composable
fun Greeting(name: String) {
    // As isSelected state is hoisted in the Greeting composable,
    // the NameList will not keep track if its items are selected or not.
    // Once items are scrolled out of the screen, their states will be
    // set to false. The behavior is intended as the goal of this
    // exercise is to keep a simple list. To keep track of selected
    // items in the list, their isSelected state should be hoisted
    // at the NameList level
    var isSelected by remember { mutableStateOf(false) }

    val backgroundColor by animateColorAsState(
        if (isSelected) Color.Red else Color.Transparent
    )

    Text (text = name, modifier = Modifier
        .padding(18.dp)
        .background(color = backgroundColor)
        .clickable(onClick = { isSelected = !isSelected }),
        // Поскольку в StuffScreen мы завернули лейаут в AppTheme,
        // которая производна от MaterialTheme, то темные атрибуты
        // будут доступны любому виджету лейаута активити
        style = MaterialTheme.typography.titleLarge
    )
}

@Composable
fun Counter(count: Int, updateCount: (Int) -> Unit) {
    // Compose provides different types of Button according to the
    // Material Design Buttons spec — Button, OutlinedButton, and
    // TextButton. In your case, you'll use a Button that has a
    // Text as the Button content showing how many times it's been clicked
    Button(
        onClick = { updateCount(count + 1) },
        colors = ButtonDefaults.buttonColors(
            containerColor = if (count > 5) Color.Green else Color.White
        )
    ) {
        Text("I've been clicked $count times")
    }
    // Since Button reads updateCount, Button will be recomposed
    // whenever it changes and will display the new value of count
}

@Preview("Text preview")
@Composable
fun DefaultPreview() {
    BasicsMain { BasicsContent() }
}

