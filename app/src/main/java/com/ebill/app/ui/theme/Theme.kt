package com.ebill.app.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColors = lightColorScheme(
    primary          = Primary,
    onPrimary        = OnPrimary,
    primaryContainer = Color(0xFFBBDEFB),
    secondary        = Secondary,
    background       = Background,
    surface          = Surface,
    onBackground     = OnBackground,
    onSurface        = OnSurface,
    surfaceVariant   = SurfaceVariant,
)

private val DarkColors = darkColorScheme(
    primary          = PrimaryDark,
    onPrimary        = OnPrimaryDark,
    primaryContainer = PrimaryVariantDark,
    secondary        = SecondaryDark,
    background       = BackgroundDark,
    surface          = SurfaceDark,
    onBackground     = OnBackgroundDark,
    onSurface        = OnSurfaceDark,
    surfaceVariant   = SurfaceVariantDark,
)

@Composable
fun EBillTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view)
                .isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = EBillTypography,
        content     = content
    )
}
