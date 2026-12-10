package com.example.guidaqytetit.ui.theme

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
    primary = Purple80,
    onPrimary = NataSfond,
    secondary = PurpleGrey80,
    tertiary = Pink80,
    background = NataSfond,
    onBackground = NataTeksti,
    surface = NataKarte,
    onSurface = NataTeksti,
    onSurfaceVariant = PurpleGrey80,
    outline = NataTeksti,
    outlineVariant = VijaDark
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    onPrimary = Letra,
    secondary = PurpleGrey40,
    tertiary = Pink40,
    background = Letra,
    onBackground = Boja,
    surface = LetraKarte,
    onSurface = Boja,
    onSurfaceVariant = PurpleGrey40,
    outline = Boja,
    outlineVariant = VijaLight
)

@Composable
fun GuidaQytetitTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // false, që telefoni të mos i përdorë ngjyrat e wallpaper-it (Hapi 8)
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
