package ru.skillbranch.sbdelivery.screens.stuff.labstates.ui

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import ru.skillbranch.sbdelivery.screens.stuff.lablayouts.ui.purple200
import ru.skillbranch.sbdelivery.screens.stuff.lablayouts.ui.purple500
import ru.skillbranch.sbdelivery.screens.stuff.lablayouts.ui.purple700
import ru.skillbranch.sbdelivery.screens.stuff.lablayouts.ui.teal200

private val darkScheme = darkColorScheme(
    primary = purple200,
    primaryContainer = purple700,
    secondary = teal200
)

private val lightScheme = lightColorScheme(
    primary = purple500,
    primaryContainer = purple700,
    secondary = teal200
)

@Composable
fun StateCodelabTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> darkScheme
        else -> lightScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = typography,
        shapes = shapes,
        content = content
    )
}
