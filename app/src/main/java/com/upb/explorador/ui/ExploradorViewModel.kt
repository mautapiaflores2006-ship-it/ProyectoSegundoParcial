package com.upb.explorador.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.upb.explorador.data.local.AppDatabase
import com.upb.explorador.data.repository.ExploradorRepository
import com.upb.explorador.model.ClimaActual
import com.upb.explorador.model.DatoGato
import com.upb.explorador.model.RazaPerro
import com.upb.explorador.util.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class EstadoRed(
    val cargando: Boolean = false,
    val error: String? = null
)

data class EstadosRed(
    val clima: EstadoRed = EstadoRed(),
    val razas: EstadoRed = EstadoRed(),
    val gatos: EstadoRed = EstadoRed()
)

data class ExploradorUiState(
    val clima: ClimaActual? = null,
    val razas: List<RazaPerro> = emptyList(),
    val datosGato: List<DatoGato> = emptyList(),
    val red: EstadosRed = EstadosRed(
        clima = EstadoRed(cargando = true),
        razas = EstadoRed(cargando = true),
        gatos = EstadoRed(cargando = true)
    )
)

class ExploradorViewModel(application: Application) : AndroidViewModel(application) {

    private val repositorio = ExploradorRepository(AppDatabase.obtener(application))

    private val _red = MutableStateFlow(EstadosRed())

    val uiState: StateFlow<ExploradorUiState> = combine(
        repositorio.observarClima(),
        repositorio.observarRazas(),
        repositorio.observarDatosGato(),
        _red
    ) { clima, razas, datosGato, red ->
        ExploradorUiState(clima = clima, razas = razas, datosGato = datosGato, red = red)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ExploradorUiState()
    )

    init {
        actualizarTodo()
    }

    fun actualizarTodo() {
        actualizarClima()
        actualizarRazas()
        actualizarGatos()
    }

    fun actualizarClima() = ejecutar(
        leer = { it.clima },
        escribir = { red, estado -> red.copy(clima = estado) }
    ) { repositorio.obtenerClima() }

    fun actualizarRazas() = ejecutar(
        leer = { it.razas },
        escribir = { red, estado -> red.copy(razas = estado) }
    ) { repositorio.obtenerRazas() }

    fun actualizarGatos() = ejecutar(
        leer = { it.gatos },
        escribir = { red, estado -> red.copy(gatos = estado) }
    ) { repositorio.obtenerDatosGato() }

    private fun ejecutar(
        leer: (EstadosRed) -> EstadoRed,
        escribir: (EstadosRed, EstadoRed) -> EstadosRed,
        llamada: suspend () -> Resultado<*>
    ) {
        if (leer(_red.value).cargando) return
        _red.update { escribir(it, EstadoRed(cargando = true)) }
        viewModelScope.launch {
            val estadoFinal = when (val resultado = llamada()) {
                is Resultado.Exito -> EstadoRed()
                is Resultado.Error -> EstadoRed(error = resultado.mensaje)
            }
            _red.update { escribir(it, estadoFinal) }
        }
    }
}
