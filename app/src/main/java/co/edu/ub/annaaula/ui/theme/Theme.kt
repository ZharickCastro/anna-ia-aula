package co.edu.ub.annaaula.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Naranja,
    onPrimary = Color.White,
    primaryContainer = NaranjaClaro,
    onPrimaryContainer = Tinta,
    secondary = Verde,
    onSecondary = Color.White,
    secondaryContainer = VerdeClaro,
    onSecondaryContainer = Verde,
    background = Arena,
    surface = Color.White,
    onBackground = Tinta,
    onSurface = Tinta
)

private val DarkColorScheme = darkColorScheme(
    primary = NaranjaOscuro,
    secondary = Color(0xFF81C784)
)

// Sin colores dinámicos del celular: la app siempre se ve con la identidad de Anna IA.
@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
