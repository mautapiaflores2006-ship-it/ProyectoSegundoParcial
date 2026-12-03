package com.upb.explorador.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.upb.explorador.model.DatoGato
import com.upb.explorador.ui.components.ContenidoSeccion

@Composable
fun GatosScreen(estado: ExploradorUiState, onReintentar: () -> Unit) {
    ContenidoSeccion(
        red = estado.red.gatos,
        hayDatos = estado.datosGato.isNotEmpty(),
        onReintentar = onReintentar
    ) {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            itemsIndexed(estado.datosGato) { _, dato ->
                TarjetaDato(dato)
            }
        }
    }
}

@Composable
private fun TarjetaDato(dato: DatoGato) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = dato.texto, style = MaterialTheme.typography.bodyLarge)
            Text(
                text = "Consultado: ${dato.fechaConsulta}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}
