package com.upb.explorador.data.remote

import com.upb.explorador.data.aDatosGato
import com.upb.explorador.model.DatoGato
import com.upb.explorador.util.ahora

class CatFactsApiClient(private val servicio: GatosService = RetrofitClient.gatos) {

    suspend fun obtenerDatos(): List<DatoGato> =
        servicio.obtenerDatos(LIMITE).aDatosGato(ahora())

    private companion object {
        const val LIMITE = 10
    }
}
