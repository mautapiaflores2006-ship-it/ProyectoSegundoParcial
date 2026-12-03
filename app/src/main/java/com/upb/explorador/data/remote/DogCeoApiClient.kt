package com.upb.explorador.data.remote

import com.upb.explorador.data.aRazas
import com.upb.explorador.model.RazaPerro

class DogCeoApiClient(private val servicio: PerrosService = RetrofitClient.perros) {

    suspend fun obtenerRazas(): List<RazaPerro> = servicio.obtenerRazas().aRazas()
}
