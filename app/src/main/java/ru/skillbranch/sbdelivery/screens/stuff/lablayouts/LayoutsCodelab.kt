package ru.skillbranch.sbdelivery.screens.stuff.lablayouts

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ru.skillbranch.sbdelivery.screens.stuff.lablayouts.ui.LayoutsCodelabTheme
import kotlin.math.max

// https://developer.android.com/codelabs/jetpack-compose-layouts#7

val topics = listOf(
    "Arts & Crafts", "Beauty", "Books", "Business", "Comics", "Culinary",
    "Design", "Fashion", "Film", "History", "Maths", "Music", "People", "Philosophy",
    "Religion", "Social sciences", "Technology", "TV", "Writing"
)

@Composable
fun LayoutsCodelab() {
    /*Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "LayoutsCodelab")
                },
                actions = {
                    IconButton(onClick = { *//* doSomething() *//* }) {
                        Icon(Icons.Filled.Favorite, contentDescription = null)
                    }
                }
            )
        }
    ) { innerPadding ->
        BodyContent(Modifier.padding(innerPadding))
    }*/
    BodyContent()
}

@Composable
fun BodyContent(modifier: Modifier = Modifier) {
    Row(modifier = modifier
        .background(color = Color.LightGray)
        // https://developer.android.com/codelabs/jetpack-compose-layouts#8
        // Modifiers will update the constraints from left to right, and then,
        // they return back the parent-size from right to left
        //--------------------
        // Variant 1. Because the constraints are propagated through the chain
        // from left to right, the constraints with which the content of the Row
        // to be measured are (300-16-16)=268 dp for both minimum and maximum
        // width and height. This means that the size of the StaggeredGrid will
        // be exactly 268x268 dp. Therefore, the final size of the scrollable Row,
        // after the modifySize chain is run from right to left, will be 300x300 dp.
        // Поскольку констрейнты навешиваются по цепочке слева-направо, то
        // сначала для Row будет задана разметка размером 300х300, а затем от
        // этой площадки отрежется с каждой стороны по 16. Для StaggeredGrid-контента
        // останется площадка размером 268х268.
        /*.size(300.dp)
        .padding(16.dp)*/
        //--------------------
        // Variant 2. In this case, the constraints that the scrollable Row and
        // padding had originally will be coerced to the size constraints to measure
        // the children. Therefore, the StaggeredGrid will be constrained to 300 dp
        // for both minimum and maximum width and height. The StaggeredGrid size
        // is 300x300 dp and as the size is modified from right to left, the padding
        // modifier will increment the size to (300+16+16)x(300+16+16)=332x332 that
        // will be the final size of the Row as well.
        // Сначала проход слева-направо. Движок игнорит паддинг, поскольку размера еще нет.
        // Движок получает размер 300х300 и устанавливает такую площадку для StaggeredGrid.
        // Затем проход справа-налево. Движок игнорит размер, поскольку он контент уже
        // измерил. Движок натыкается на паддинг и задает внешние отступы, добавляя
        // их к уже посчитанной площадке. Получается площадка 332х332, которая задается для Row
        .padding(16.dp)
        .size(300.dp)
        //--------------------
        // Делаем ряд скроллируемым на случай, если в экран не поместятся все чипы
        .horizontalScroll(rememberScrollState())
    ) {
            StaggeredGrid {
                for (topic in topics) {
                    Chip(modifier = Modifier.padding(8.dp), text = topic)
                }
            }
    }
}

@Composable
fun StaggeredGrid(
    modifier: Modifier = Modifier,
    /** Число рядов в сетке */
    rows: Int = 3,
    content: @Composable () -> Unit
) {
    Layout(
        modifier = modifier,
        content = content
    ) { measurables, constraints ->

        // Keep track of the width of each row
        val rowWidths = IntArray(rows) { 0 }

        // Keep track of the max height of each row
        val rowHeights = IntArray(rows) { 0 }

        // Don't constrain child views further, measure them with given constraints
        // List of measured children
        val placeables = measurables.mapIndexed { index, measurable ->
            // Measure each child
            val placeable = measurable.measure(constraints)
            // When measuring our children, we should also keep track of what's
            // the width and the max height of each row
            // Вычисляем ряд, в котором должен находится кусок разметки measurable
            val row = index % rows
            // Обновляем в массиве rowWidths ширину этого ряда путем добавления
            // к имеющейся ширине ширины нового куска разметки в этом ряду
            rowWidths[row] += placeable.width
            // Обновляем в массиве rowWHeights высоту этого ряда
            rowHeights[row] = max(rowHeights[row], placeable.height)
            // Отдаем в список placeables элемент под индексом index
            placeable
        }

        // Grid's width is the widest row
        // Находим ширину всей сетки с учетом ограничений по ширине. При полном
        // отсутствии кусков разметки в сетке массив rowWidths будет пустым - тогда
        // задаем ширину сетки как минимальную
        val width = rowWidths.maxOrNull()
            ?.coerceIn(constraints.minWidth.rangeTo(constraints.maxWidth)) ?: constraints.minWidth

        // Grid's height is the sum of the tallest element of each row
        // coerced to the height constraints
        // Находим высоту всей сетки с учетом ограничений по высоте.
        val height = rowHeights.sumOf { it }
            .coerceIn(constraints.minHeight.rangeTo(constraints.maxHeight))

        // Y of each row, based on the height accumulation of previous rows
        // Вычисляем У-позицию каждого ряда в сетке
        val rowY = IntArray(rows) { 0 }
        for (i in 1 until rows) {
            rowY[i] = rowY[i - 1] + rowHeights[i - 1]
        }

        // Set the size of the parent layout
        // Задаем размер сетки, а в лямбде позиционируем каждый кусок разметки внутри сетки
        layout(width, height) {
            // x co-ord we have placed up to, per row
            // Создаем массив из трех (rows) элементов и заполняем его нулями
            val rowX = IntArray(rows) { 0 }

            placeables.forEachIndexed { index, placeable ->
                val row = index % rows
                placeable.placeRelative(
                    // первый кусок разметки из ряда row будет иметь x -> 0
                    x = rowX[row],
                    y = rowY[row]
                )
                // Обновляем значение в массиве (для ряда row), чтобы сдвинуть следующий
                // кусок разметки из этого ряда вправо на ширину текущего куска
                rowX[row] += placeable.width
            }
        }
    }
}

@Composable
fun Chip(modifier: Modifier = Modifier, text: String) {
    Card(
        modifier = modifier,
        border = BorderStroke(color = Color.Black, width = Dp.Hairline),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(start = 8.dp, top = 4.dp, end = 8.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(16.dp, 16.dp)
                    .background(color = MaterialTheme.colors.secondary)
            )
            Spacer(Modifier.width(4.dp))
            Text(text = text)
        }
    }
}

@Preview
@Composable
fun ChipPreview() {
    LayoutsCodelabTheme {
        Chip(text = "Hi there")
    }
}

@Preview
@Composable
fun LayoutsCodelabPreview() {
    LayoutsCodelabTheme {
        LayoutsCodelab()
    }
}
