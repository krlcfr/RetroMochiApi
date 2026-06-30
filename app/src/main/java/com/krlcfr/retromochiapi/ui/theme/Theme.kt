package com.krlcfr.retromochiapi.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val CultColorScheme = darkColorScheme(
    primary = RojoCulto,
    onPrimary = BeigePergamino,
    secondary = DoradoRitual,
    onSecondary = NegroProfundo,
    tertiary = MoradoMistico,
    onTertiary = BeigePergamino,
    background = NegroProfundo,
    onBackground = BeigePergamino,
    surface = NegroSuperficie,
    onSurface = BeigePergamino,
    surfaceVariant = RojoCultoOscuro,
    onSurfaceVariant = BeigeOpaco
)

@Composable
fun RetroMochiApiTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CultColorScheme,
        typography = Typography,
        content = content
    )
}
