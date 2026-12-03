package com.upb.explorador.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel

private enum class Pestana(val titulo: String, val icono: ImageVector) {
    CLIMA("Clima", Icons.Filled.Cloud),
    PERROS("Perros", Icons.Filled.Pets),
    GATOS("Gatos", Icons.Filled.Info)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploradorApp(viewModel: ExploradorViewModel = viewModel()) {
    val estado by viewModel.uiState.collectAsState()
    var indice by rememberSaveable { mutableStateOf(0) }
    val pestana = Pestana.entries[indice]

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text("Explorador de Naturaleza y Clima") },
                actions = {
                    IconButton(onClick = viewModel::actualizarTodo) {
                        Icon(Icons.Filled.Refresh, contentDescription = "Actualizar todo")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        bottomBar = {
            NavigationBar {
                Pestana.entries.forEachIndexed { posicion, opcion ->
                    NavigationBarItem(
                        selected = posicion == indice,
                        onClick = { indice = posicion },
                        icon = { Icon(opcion.icono, contentDescription = null) },
                        label = { Text(opcion.titulo) }
                    )
                }
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (pestana) {
                Pestana.CLIMA -> ClimaScreen(estado, onReintentar = viewModel::actualizarClima)
                Pestana.PERROS -> PerrosScreen(estado, onReintentar = viewModel::actualizarRazas)
                Pestana.GATOS -> GatosScreen(estado, onReintentar = viewModel::actualizarGatos)
            }
        }
    }
}
