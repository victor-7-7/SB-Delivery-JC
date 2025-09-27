package ru.skillbranch.sbdelivery.screens.menu.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.annotation.ExperimentalCoilApi
import coil3.compose.rememberAsyncImagePainter
import coil3.request.ImageRequest
import coil3.request.crossfade
import coil3.request.error
import coil3.request.placeholder
import ru.skillbranch.sbdelivery.R
import ru.skillbranch.sbdelivery.domain.CategoryItem
import ru.skillbranch.sbdelivery.screens.components.LazyGrid
import ru.skillbranch.sbdelivery.screens.root.ui.AppTheme

@OptIn(ExperimentalCoilApi::class)
@Composable
fun MenuItem(
    item: CategoryItem,
    modifier: Modifier = Modifier,
    onClick: (CategoryItem) -> Unit
) {
    Card(modifier = modifier
        .fillMaxWidth()
        .aspectRatio(1f)
        .clickable { onClick(item) }
    ) {
        Layout(
            modifier = modifier.padding(bottom = 40.dp),
            content = {
                val painter = rememberAsyncImagePainter(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(item.icon) //this is svg icon
                        .crossfade(true)
                        .placeholder(R.drawable.img_empty_place_holder)
                        // Sets a drawable or resource ID to be displayed if the image loading fails
                        .error(R.drawable.img_empty_place_holder)
                        .build()
                )

                Icon(
                    painter = painter,
                    contentDescription = item.title,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = modifier.padding(start = 24.dp, top = 16.dp, end = 24.dp)
                    )

                Text(
                    text = item.title,
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.W700,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 4.dp)
                )
            }

        ) { measurables, constraints ->
            val placeables = measurables.map { measurable ->
                measurable.measure(constraints)
            }
            var yPosition = 0
            layout(constraints.maxWidth, constraints.maxHeight) {
                placeables.forEach { placeable ->
                    placeable.placeRelative(x = 0, y = yPosition)
                    yPosition += placeable.height
                }
            }
        }
    }

}

@Composable
@Preview
fun MenuPreview() {
    AppTheme {
        Row {
            MenuItem(
                item = CategoryItem("0", "test test ", "null", 0, null),
                modifier = Modifier.requiredWidth(140.dp),
                onClick = {})

            MenuItem(
                item = CategoryItem("0", "test test test test test", "null", 0, null),
                modifier = Modifier.requiredWidth(140.dp),
                onClick = {})
        }

    }
}

@Composable
@Preview
fun MenuGridPreview() {

    val items = listOf(
        CategoryItem("0", "test", null, 0, null),
        CategoryItem("1", "test1", null, 1, null),
        CategoryItem("2", "test2", null, 2, null),
        CategoryItem("3", "test3", null, 2, null),
        CategoryItem("4", "test2", null, 2, null),
    )
    AppTheme {
        LazyGrid(
            items = items,
            itemsInRow = 2,
            cellsPadding = 16.dp
        ) {
            MenuItem(it) { }
        }
    }
}

