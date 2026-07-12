package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme =
  darkColorScheme(
    primary = MizanGoldAccent,
    secondary = MizanOliveAccent,
    tertiary = MizanSoftGreen,
    background = MizanDarkBackground,
    surface = MizanDarkSurface,
    onBackground = MizanTextLight,
    onSurface = MizanTextLight
  )

private val LightColorScheme =
  lightColorScheme(
    primary = MizanNavyPrimary,
    secondary = MizanGoldAccent,
    tertiary = MizanOliveAccent,
    background = MizanBackgroundLight,
    surface = MizanSurfaceLight,
    onPrimary = MizanTextLight,
    onSecondary = MizanTextLight,
    onBackground = MizanTextDark,
    onSurface = MizanTextDark
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Force premium colors instead of OS dynamic colors by default so the brand is retained
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }

      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
