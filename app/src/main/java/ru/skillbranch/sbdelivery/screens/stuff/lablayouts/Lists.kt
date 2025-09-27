package ru.skillbranch.sbdelivery.screens.stuff.lablayouts

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.annotation.ExperimentalCoilApi
import coil3.compose.rememberAsyncImagePainter
import coil3.request.ImageRequest
import coil3.request.crossfade
import coil3.request.error
import coil3.request.placeholder
import kotlinx.coroutines.launch
import ru.skillbranch.sbdelivery.R

// https://developer.android.com/codelabs/jetpack-compose-layouts#5

@Composable
fun SimpleColumn() {
    // As Column doesn't handle scrolling by default, some items
    // aren't visible as they're outside of the screen
    Column {
        repeat(100) {
            Text("Item #$it", style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Preview
@Composable
fun SimpleColumnPreview() {
    SimpleColumn()
}

@Composable
fun SimpleList() {
    // We save the scrolling position with this state that can also
    // be used to programmatically scroll the list
    val scrollState = rememberScrollState()
    // Add the verticalScroll modifier to enable scrolling within the Column
    Column(Modifier.verticalScroll(scrollState)) {
        repeat(100) {
            Text("Item #$it", style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Preview
@Composable
fun SimpleListPreview() {
    SimpleList()
}

@Composable
fun LazyList() {
    // We save the scrolling position with this state
    val scrollState = rememberLazyListState()
    // The Column renders all the list items, even the ones not visible
    // on the screen, which is a performance issue when the list size gets
    // bigger. To avoid this problem, use LazyColumn, which renders only
    // the visible items on screen, allowing performance gains and doesn't
    // need to scroll modifier
    LazyColumn(state = scrollState) {
        // LazyColumn has a DSL (https://developer.android.com/jetpack/compose/kotlin#dsl)
        // to describe its list content. You will use items, which can take a number
        // as list size. It also supports arrays and lists
        items(100) {
            Text("Item #$it", style = MaterialTheme.typography.titleMedium)
        }
    // Kotlin allows creating domain-specific languages (DSLs) with
    // type-safe builders. DSLs allow building complex hierarchical data
    // structures in a more maintainable and readable way
    }
}

@Preview
@Composable
fun LazyListPreview() {
    LazyList()
}

@ExperimentalCoilApi
@Composable
fun ImageListItem(index: Int) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        val painter = rememberAsyncImagePainter(
            model = ImageRequest.Builder(LocalContext.current)
                .data("https://developer.android.com/images/brand/Android_Robot.png")
                .build()
        )
        Image(
            painter = painter,
            contentDescription = "Android Logo",
            modifier = Modifier.size(50.dp)
        )
        Spacer(Modifier.width(10.dp))
        Text("Item #$index", style = MaterialTheme.typography.titleMedium)
    }
}

@Preview
@ExperimentalCoilApi
@Composable
fun ImageListItemPreview() {
    ImageListItem(1)
}

@ExperimentalCoilApi
@Composable
fun ImageList() {
    // We save the scrolling position with this state
    val scrollState = rememberLazyListState()

    LazyColumn(state = scrollState) {
        items(100) {
            ImageListItem(it)
        }
    }
}

@Preview
@ExperimentalCoilApi
@Composable
fun ImageListPreview() {
    ImageList()
}

@ExperimentalCoilApi
@Composable
fun ScrollingList() {
    val listSize = 100
    // We save the scrolling position with this state
    val scrollState = rememberLazyListState()
    // We save the coroutine scope where our animated scroll will be executed
    val coroutineScope = rememberCoroutineScope()

    Column {
        Row {
            Button(onClick = {
                coroutineScope.launch {
                    // 0 is the first item index
                    scrollState.animateScrollToItem(0)
                }
            }) {
                Text("Scroll to the top")
            }

            Spacer(modifier = Modifier.width(16.dp))

            Button(onClick = {
                coroutineScope.launch {
                    // listSize - 1 is the last index of the list
                    scrollState.animateScrollToItem(listSize - 1)
                }
            }) {
                Text("Scroll to the end")
            }
        }

        LazyColumn(state = scrollState) {
            items(listSize) {
                ImageListItem(it)
            }
        }
    }
}

@Preview
@ExperimentalCoilApi
@Composable
fun ScrollingListPreview() {
    ScrollingList()
}
