package com.example.levelupgamer_grupo7.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = ElectricBlue,    // Color principal para botones y elementos interactivos.
    secondary = NeonGreen,     // Color secundario para otros elementos.
    background = GamerBlack,   // Color de fondo de la app.
    surface = GamerBlack,      // Color para superficies como las Cards.
    onPrimary = GamerWhite,    // Color del texto sobre el color primario (ej. texto en un botón azul).
    onSecondary = GamerBlack,  // Color del texto sobre el color secundario.
    onBackground = GamerWhite, // Color del texto sobre el fondo.
    onSurface = GamerWhite     // Color del texto sobre las superficies.
)
private val LightColorScheme = lightColorScheme(
    primary = ElectricBlue,
    secondary = NeonGreen,
    background = GamerBlack,
    surface = GamerBlack,
    onPrimary = GamerWhite,
    onSecondary = GamerBlack,
    onBackground = GamerWhite,
    onSurface = GamerWhite
)
@Composable
fun LevelUpGamer_Grupo7Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}