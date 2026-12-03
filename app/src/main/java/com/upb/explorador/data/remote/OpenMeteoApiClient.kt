package com.upb.explorador.data.remote

import com.upb.explorador.data.aClimaActual
import com.upb.explorador.model.ClimaActual

class OpenMeteoApiClient(private val servicio: ClimaService = RetrofitClient.clima) {

    suspend fun obtenerClima(): ClimaActual =
        servicio.obtenerClima(LATITUD, LONGITUD, VARIABLES, ZONA_HORARIA).aClimaActual()

    private companion object {
        const val LATITUD = -16.5
        const val LONGITUD = -68.15
        const val VARIABLES = "temperature_2m,relative_humidity_2m,wind_speed_10m"
        const val ZONA_HORARIA = "America/La_Paz"
    }
}
