package ru.skillbranch.sbdelivery.screens.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import ru.skillbranch.sbdelivery.R

@Composable
fun AboutDialog(onDismiss: () -> Unit) {
    AlertDialog(
        // onDismissRequest -> Executes when the user tries to dismiss the Dialog
        // by clicking outside or pressing the back button. This is not called
        // when the dismiss button is clicked
        onDismissRequest = { onDismiss() },
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "О приложении SBDelivery",
                    color = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.weight(1f))
                IconButton(
                    onClick = { onDismiss() },
                    modifier = Modifier.size(18.dp)
                ) {
                    Icon(
                        tint = MaterialTheme.colorScheme.onBackground,
                        painter = painterResource(R.drawable.ic_baseline_close_24),
                        contentDescription = "Close"
                    )
                }
            }
        },
        text = {
            Text(
                text = "Приложение создано студентом Victor Ivantsov при прохождении " +
                        "курса \"Middle Android Developer на Kotlin\" на образовательном портале " +
                        "Skill-Branch (https://skill-branch.ru). В приложении используется " +
                        "технология Google Jetpack Compose",
                color = MaterialTheme.colorScheme.onSurface
            )
        },
        confirmButton = {
            HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.onSurface)
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.padding(all = 8.dp)
                ) {
                TextButton(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onDismiss() },
                ) {
                    Text("Ok", color = MaterialTheme.colorScheme.secondary)
                }
            }
        }
    )
}



