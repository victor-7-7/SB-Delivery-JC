package ru.skillbranch.sbdelivery.screens.stuff

import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.toSize
import coil3.annotation.ExperimentalCoilApi
import ru.skillbranch.sbdelivery.R
import ru.skillbranch.sbdelivery.screens.root.logic.Msg
import ru.skillbranch.sbdelivery.screens.root.ui.AppTheme
import ru.skillbranch.sbdelivery.screens.stuff.lablayouts.LayoutsCodelab
import ru.skillbranch.sbdelivery.screens.stuff.lablayouts.TwoTexts
import ru.skillbranch.sbdelivery.screens.stuff.labstates.TodoActivityScreen
import ru.skillbranch.sbdelivery.screens.stuff.labstates.ui.StateCodelabTheme

@ExperimentalCoilApi
@ExperimentalComposeUiApi
@ExperimentalAnimationApi
@Composable
fun StuffScreen(state: StuffFeature.State, accept: (Msg) -> Unit) {
    AppTheme {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            SimpleExposedDropDownMenu(accept)

            Spacer(modifier = Modifier.height(12.dp))

            when (state.uiState) {
                is StuffUiState.Value -> {
                    when (state.uiState.stuff) {
                        // https://developer.android.com/jetpack/compose/tutorial
                        "Conversation" -> Conversation(SampleData.conversationSample)
                        // https://developer.android.com/codelabs/jetpack-compose-basics#0
                        "Basics" -> BasicsMain { BasicsContent() }
                        "Layouts" -> {
                            // https://developer.android.com/codelabs/jetpack-compose-layouts#7
                            LayoutsCodelab()
                            // https://developer.android.com/codelabs/jetpack-compose-layouts#5
                             /*ScrollingList()*/
                            // https://developer.android.com/codelabs/jetpack-compose-layouts#6
                            /*MyOwnColumn {
                                Text("ru.skillbranch.sbdelivery.screens.stuff.lablayouts.MyOwnColumn")
                                Text("places items")
                                Text("vertically.")
                                Text("We've done it by hand!")
                            }*/
                        }
                        "Constraint" -> {
                            // https://developer.android.com/codelabs/jetpack-compose-layouts#9
                            /*ConstraintLayoutContent()*/
                            /*ConstraintLayoutContentExample2()*/
                            // https://developer.android.com/codelabs/jetpack-compose-layouts#10
                            Surface(color = Color.Blue) {
                                TwoTexts(text1 = "Hi", text2 = "There There There There There There")
                            }
                        }
                        "States" -> {
                            // https://developer.android.com/codelabs/jetpack-compose-state#0
                            /*TodoActivityScreen()*/
                            /*StateCodelabTheme { TodoActivityScreen() }*/
                            StateCodelabTheme { Surface { TodoActivityScreen() } }
                        }

                        "Example-N" -> Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Text(
                                text = "Здесь будет пример N",
                                fontSize = 18.sp,
                                color = MaterialTheme.colorScheme.onPrimary,
                            )
                        }
                    }
                }

                is StuffUiState.Empty -> {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = "Пока ничего нет. Выберите пример",
                            fontSize = 18.sp,
                            color = MaterialTheme.colorScheme.onPrimary,
                        )
                    }
                }

                is StuffUiState.Loading -> {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        CircularProgressIndicator(color = MaterialTheme.colorScheme.secondary)
                    }
                }
            }
        }
    }
}

// Exposed dropdown menu
// https://stackoverflow.com/questions/67111020/exposed-drop-down-menu-for-jetpack-compose
// Как кастомизировать
// https://stackoverflow.com/questions/66781028/jetpack-compose-dropdownmenu-with-rounded-corners
@Composable
fun SimpleExposedDropDownMenu(accept: (Msg) -> Unit) {
    var isExpanded by remember { mutableStateOf(false) }
    val menuItems = listOf("Conversation", "Basics", "Layouts", "Constraint", "States", "Example-N")
    var selectedItem by remember { mutableStateOf("") }
    var textFieldSize by remember { mutableStateOf(Size.Zero)}
    //it requires androidx.compose.material:material-icons-extended
    val icon = if (isExpanded) Icons.Filled.ArrowDropUp else Icons.Filled.ArrowDropDown

    Column {
        OutlinedTextField(
            value = selectedItem,
            onValueChange = {/*Nothing to do*/},
            modifier = Modifier
                .fillMaxWidth()
                .onGloballyPositioned { coordinates ->
                    //This value is used to assign to the DropDown the same width
                    textFieldSize = coordinates.size.toSize()
                },
            readOnly = true,
            textStyle = TextStyle(
                color = colorResource(R.color.colorOnPrimary),
                fontSize = 16.sp
            ),
            label = {Text("Пример")},
            trailingIcon = {
                Icon(icon,"contentDescription",
                    Modifier.clickable { isExpanded = !isExpanded })
            },
            // Это не работает как надо
            /*colors = TextFieldDefaults.outlinedTextFieldColors(
                textColor = colorResource(R.color.colorOnPrimary)
            ),*/
        )

        DropdownMenu(
            expanded = isExpanded,
            onDismissRequest = { isExpanded = false },
            modifier = Modifier
                .width(with(LocalDensity.current){textFieldSize.width.toDp()})
        ) {
            menuItems.forEach { it ->
                DropdownMenuItem(
                    text = { Text(it) },
                    onClick = {
                        selectedItem = it
                        isExpanded = false
                        accept(Msg.Stuff(stuffMsg = StuffFeature.Msg.ShowExample(it)))
                    }
                )
            }
        }
    }
}


@Preview
@Composable
fun PreviewSimpleExposedDropDownMenu() {
    AppTheme {
        SimpleExposedDropDownMenu {}
    }
}



