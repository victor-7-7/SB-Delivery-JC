package ru.skillbranch.sbdelivery.screens.stuff.lablayouts

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.offset
import ru.skillbranch.sbdelivery.screens.stuff.lablayouts.ui.LayoutsCodelabTheme

// https://developer.android.com/codelabs/jetpack-compose-layouts#6

@Composable
fun MyOwnColumn(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Layout(
        modifier = modifier,
        content = content
    ) { measurables, constraints ->
        // Don't constrain child views further, measure them with given constraints
        // List of measured children
        val placeables = measurables.map { measurable ->
            // Measure each child
            measurable.measure(constraints.offset(vertical = -16))
        }
        // Now that you have the list of measured children in our logic,
        // before positioning them on the screen, you need to calculate
        // the size of our version of Column
        // In order to place the children vertically, we keep track of the y
        // coordinate we have placed children up to
        var yPosition = 0
        // As you're making it as big as its parent, the size of it is the
        // constraints passed in by the parent. Specify the size of our own
        // Column by calling the layout(width, height) method, which also gives
        // you the lambda used for placing the children
        // Set the size of the layout as big as it can
        layout(constraints.maxWidth, constraints.maxHeight) {
            // Place children in the parent layout
            placeables.forEach { placeable ->
                // Position item on the screen
                placeable.placeRelative(x = 0, y = yPosition)
                // Record the y co-ord placed up to
                yPosition += placeable.height
            }
        }
    }
}

@Preview
@Composable
fun MyOwnColumnPreview() {
    LayoutsCodelabTheme {
        Surface(Modifier.padding(8.dp)) {
            MyOwnColumn {
                Text("ru.skillbranch.sbdelivery.screens.stuff.lablayouts.MyOwnColumn")
                Text("places items")
                Text("vertically.")
                Text("We've done it by hand!")
            }
        }
    }
}
