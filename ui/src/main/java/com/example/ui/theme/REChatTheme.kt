package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Design Tokens matching iOS Theme
val REPrimaryAccent = Color(0xFFDA2B1C)
val RESecondaryAccent = Color(0xFFEA2A27)
val REButtonAccent = Color(0xFFEF4022)
val REWarningAccent = Color(0xFFA9A280)
val REDangerAccent = Color(0xFF57100C)
val REBackground = Color(0xFF000000)
val RETabBackground = Color(0xFF1F1F1F)
val RESurface = Color(0xFF282828)
val REDivider = Color(0xFF2A2A2A)
val RETextPrimary = Color(0xFFFFFFFF)
val RETextSecondary = Color(0xFF9E9E9E)
val RETabInactive = Color(0xFF6B6B6B)

// [T1] Theme is dark only. Never generate light mode UI code.
private val REDarkColorScheme = darkColorScheme(
    primary = REPrimaryAccent,
    secondary = RESecondaryAccent,
    error = REDangerAccent,
    background = REBackground,
    surface = RESurface,
    surfaceVariant = RETabBackground,
    outlineVariant = REDivider, 
    onPrimary = RETextPrimary,
    onBackground = RETextPrimary,
    onSurface = RETextPrimary,
    onSurfaceVariant = RETextSecondary
)

// [AR4] REChatTheme is the single point of customization.
@Composable
fun REChatTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = REDarkColorScheme,
        // Typography [T6] relies on the default system font (Roboto) unless overridden here.
        content = content
    )
}
