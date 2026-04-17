package com.chatty.chatapp.ui.theme

// Standard Android and Compose imports for theming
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

// Define the color palette for Dark Mode
private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

// Define the color palette for Light Mode
private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
)

/**
 * Main theme Composable for the application.
 * It manages light/dark mode and dynamic coloring (Android 12+).
 */
@Composable
fun ChatAppTheme(
    // Check if the system is currently in dark mode
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+ (Material You)
    dynamicColor: Boolean = true,
    // The UI content that this theme will be applied to
    content: @Composable () -> Unit
) {
    // Determine which color scheme to use based on settings and OS version
    val colorScheme = when {
        // If dynamic color is supported and enabled, use the system's generated colors
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        // Use our custom dark scheme if dark mode is on
        darkTheme -> DarkColorScheme
        // Default to our custom light scheme
        else -> LightColorScheme
    }

    // Apply the chosen color scheme and typography to the entire content
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
