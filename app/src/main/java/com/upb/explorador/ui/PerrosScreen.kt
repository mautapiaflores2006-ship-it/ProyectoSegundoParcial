package com.upb.explorador.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.upb.explorador.model.RazaPerro
import com.upb.explorador.ui.components.ContenidoSeccion

@Composable
fun PerrosScreen(estado: ExploradorUiState, onReintentar: () -> Unit) {
    ContenidoSeccion(
        red = estado.red.razas,
        hayDatos = estado.razas.isNotEmpty(),
        onReintentar = onReintentar
    ) {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                Text(
                    text = "${estado.razas.size} razas de perros",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            items(estado.razas, key = { it.nombre }) { raza ->
                TarjetaRaza(raza)
            }
        }
    }
}

@Composable
private fun TarjetaRaza(raza: RazaPerro) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = raza.nombre.capitalizar(),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = if (raza.subrazas.isEmpty()) {
                    "Sin subrazas"
                } else {
                    "Subrazas: " + raza.subrazas.joinToString(", ") { it.capitalizar() }
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private fun String.capitalizar(): String = replaceFirstChar { it.uppercase() }
