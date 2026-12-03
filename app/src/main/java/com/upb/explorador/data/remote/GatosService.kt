package com.upb.explorador.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface GatosService {
    @GET("facts")
    suspend fun obtenerDatos(@Query("limit") limite: Int): GatosResponse
}
