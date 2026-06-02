package br.fatec.dashboard.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color

val UpBarberYellow = Color(0xFFFFD700)
val UpBarberBackground = Color(0xFF131313)
val UpBarberSurface = Color(0xFF1E1E1E)
val UpBarberTextPrimary = Color(0xFFE5E2E1)
val UpBarberTextSecondary = Color(0xFFC7C6C6)
val UpBarberError = Color(0xFFFFB4AB)
val UpBarberBorder = Color(0xFF2A2A2A)

val DarkColors = darkColorScheme(
    primary = UpBarberYellow,
    onPrimary = Color(0xFF3A3000),
    secondary = UpBarberTextSecondary,
    background = UpBarberBackground,
    surface = UpBarberSurface,
    onBackground = UpBarberTextPrimary,
    onSurface = UpBarberTextPrimary,
    error = UpBarberError
)
