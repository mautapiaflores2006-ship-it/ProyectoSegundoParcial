package com.upb.explorador.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val EsquemaClaro = lightColorScheme(
    primary = Color(0xFF2F5D62),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD5E8E3),
    onPrimaryContainer = Color(0xFF0B2A2D),
    secondary = Color(0xFF5E8C61),
    secondaryContainer = Color(0xFFDCEBD9),
    background = Color(0xFFF3F8F4),
    surface = Color.White,
    surfaceVariant = Color(0xFFE6EFEA)
)

@Composable
fun ExploradorTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = EsquemaClaro, content = content)
}
