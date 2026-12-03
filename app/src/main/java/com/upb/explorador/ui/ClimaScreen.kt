package com.upb.explorador.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.upb.explorador.model.ClimaActual
import com.upb.explorador.ui.components.ContenidoSeccion

@Composable
fun ClimaScreen(estado: ExploradorUiState, onReintentar: () -> Unit) {
    val clima = estado.clima
    ContenidoSeccion(
        red = estado.red.clima,
        hayDatos = clima != null,
        onReintentar = onReintentar
    ) {
        if (clima != null) ClimaContenido(clima)
    }
}

@Composable
private fun ClimaContenido(clima: ClimaActual) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "La Paz, Bolivia",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("Temperatura", style = MaterialTheme.typography.labelLarge)
                Text(
                    text = "${clima.temperatura} °C",
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                FilaDato("Humedad", "${clima.humedad} %")
                HorizontalDivider()
                FilaDato("Velocidad del viento", "${clima.velocidadViento} km/h")
                HorizontalDivider()
                FilaDato("Zona horaria", clima.zonaHoraria)
                HorizontalDivider()
                FilaDato("Fecha y hora", clima.fechaHora.replace('T', ' '))
            }
        }
    }
}

@Composable
private fun FilaDato(etiqueta: String, valor: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(text = etiqueta, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = valor, fontWeight = FontWeight.SemiBold)
    }
}
