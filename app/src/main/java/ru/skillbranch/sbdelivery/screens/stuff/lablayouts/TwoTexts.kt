package ru.skillbranch.sbdelivery.screens.stuff.lablayouts

import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.skillbranch.sbdelivery.screens.stuff.lablayouts.ui.LayoutsCodelabTheme

// https://developer.android.com/codelabs/jetpack-compose-layouts#10

@Composable
fun TwoTexts(modifier: Modifier = Modifier, text1: String, text2: String) {
    // ---------- Var 1 ------------------
    /*Row(modifier = modifier) {*/
    // ---------- Var 2 ------------------
    Row(modifier = modifier.height(IntrinsicSize.Min)) {
    // -----------------------------------
        Text(
            fontSize = 24.sp,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .weight(1f)
                .padding(start = 4.dp)
                .wrapContentWidth(Alignment.Start),
            text = text1
        )

        HorizontalDivider(
            modifier = Modifier.fillMaxHeight().width(2.dp),
            thickness = DividerDefaults.Thickness,
            color = Color.Black
        )

        Text(
            fontSize = 24.sp,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .weight(1f)
                .padding(end = 4.dp)
                .wrapContentWidth(Alignment.End),
            text = text2
        )
    }
}

@Preview
@Composable
fun TwoTextsPreview() {
    LayoutsCodelabTheme {
        Surface(color = Color.Blue) {
            TwoTexts(text1 = "Hi", text2 = "there")
        }
    }
}
