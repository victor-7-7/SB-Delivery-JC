package ru.skillbranch.sbdelivery.screens.stuff.lablayouts

import ru.skillbranch.sbdelivery.screens.stuff.lablayouts.ui.LayoutsCodelabTheme
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.AlignmentLine
import androidx.compose.ui.layout.FirstBaseline
import androidx.compose.ui.layout.layout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// https://developer.android.com/codelabs/jetpack-compose-layouts#6

// then => concatenates this modifier with another
fun Modifier.firstBaselineToTop(firstBaselineToTop: Dp) = this.then(
    layout { measurable, constraints ->
        // Measure the composable by calling measurable.measure(constraints).
        // When calling measure(constraints), you can pass in the given constraints
        // of the composable available in the constraints lambda parameter or create
        // your own. The result of a measure() call on a Measurable is a Placeable
        // Берем кусок разметки (measurable) и просим ее измерить себя
        val placeable = measurable.measure(constraints)
        // Check the composable has a first baseline
        // Проверяем, что измеренный кусок разметки (placeable) имеет
        // свойство FirstBaseline
        check(placeable[FirstBaseline] != AlignmentLine.Unspecified)
        val firstBaseline = placeable[FirstBaseline]
        val placeableY = firstBaselineToTop.roundToPx() - firstBaseline
        // The height of our composable will be the composable's height
        // with the desired top-to-baseline height minus the first baseline.
        val height = placeable.height + placeableY
        // The width of our composable will be the width of the measured
        // composable - placeable.width
        // Now that the composable has been measured and you calculated its size
        // you need specify it by calling the layout(width, height) method
        // which also accepts a lambda used for placing the content
        layout(placeable.width, height) {
            // Where the composable gets placed.
            // Now, you can position the composable on the screen by calling
            // placeable.placeRelative(x, y). If you don't call placeRelative,
            // the composable won't be visible. placeRelative automatically
            // adjusts the position of the placeable based on the current layoutDirection
            placeable.placeRelative(0, placeableY)
        }
    }
)

// To verify this works as expected, you can use this modifier on a Text composable

@Preview
@Composable
fun TextWithPaddingToBaselinePreview() {
    LayoutsCodelabTheme {
        Text("Hi there!", Modifier.firstBaselineToTop(32.dp))
    }
}

@Preview
@Composable
fun TextWithNormalPaddingPreview() {
    LayoutsCodelabTheme {
        Text("Hi there!", Modifier.padding(top = 32.dp))
    }
}
