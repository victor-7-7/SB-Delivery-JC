package ru.skillbranch.sbdelivery.screens.stuff.lablayouts

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.skillbranch.sbdelivery.screens.stuff.lablayouts.ui.LayoutsCodelabTheme

// Most composables accept an optional modifier parameter to make them more
// flexible, enabling the caller to modify them. If you're creating your own
// composable, consider having a modifier as a parameter, default it to Modifier
// (i.e. empty modifier that doesn't do anything)
@Composable
fun PhotographerCard(modifier: Modifier = Modifier) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .padding(8.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(color = MaterialTheme.colorScheme.surface)
            .clickable(onClick = { /* Ignoring onClick */ })
            .padding(16.dp)
            // Порядок звеньев в цепочке имеет значение. В цепочке
            // clickable-padding вся область в Row будет кликабельна.
            // А в цепочке padding-clickable отступы не будут кликабельны.
            // В цепочке padding8-clickable-padding16 происходит следующее.
            // Сначала от исходной области в Row отрезается по 8 dp с каждой
            // стороны. У оставшейся области закругляются углы с радиусом в 4 dp.
            // Затем область с закругленными углами закрашивается бэкграундом
            // и делается кликабельной. После этого от нее отрезается по 16 dp
            // с каждой стороны и получившаяся область будет размещать внутри
            // себя контент - это так называемый RowScope
    ) {
        // While the picture is loading, you might want to show a placeholder.
        // For that, you can use a Surface where we specify a circle shape
        // and the placeholder color. To specify how big it should be, we
        // can use the size modifier
        Surface(
            modifier = Modifier.size(50.dp),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f)
        ) {
            // Image goes here
        }
        /*Image(
            painter = painterResource(id = R.drawable.profile_picture),
            contentDescription = null,
            modifier = Modifier
                .padding(start = 8.dp)
                .size(40.dp)
                .clip(CircleShape)
                .border(1.5.dp, MaterialTheme.colors.secondaryVariant, CircleShape)
        )*/
        Column(
            modifier = Modifier
                .padding(start = 8.dp)
                // Some layouts offer modifiers that are only applicable to them and
                // their layout characteristics. For example composables in a Row can
                // access certain modifiers (from the RowScope receiver of Row's content)
                // that make sense there such as weight or align. This scoping offers
                // type-safety, so you cannot accidentally use a modifier which does not
                // make sense in another layout
                .align(Alignment.CenterVertically)
            // Align the element vertically within the Row. This alignment will have
            // priority over the Row's verticalAlignment parameter
        ) {
            Text("Alfred Sisley", fontWeight = FontWeight.Bold)
            // CompositionLocalProvider allows us to pass data implicitly through
            // the composition tree. In this case, we're accessing ContentAlpha.medium,
            // the medium opacity level, which is defined at the theme level in this
            // case by MaterialTheme
            CompositionLocalProvider(
                // https://developer.android.com/develop/ui/compose/designsystems/material2-material3#emphasis-and
                LocalContentColor provides MaterialTheme.colorScheme.onSurfaceVariant
            ) {
                Text("3 minutes ago", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Preview
@Composable
fun PhotographerCardPreview() {
    LayoutsCodelabTheme {
        PhotographerCard()
    }
}
