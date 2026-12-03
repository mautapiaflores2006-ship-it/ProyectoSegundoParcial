package com.upb.explorador.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface ClimaService {
    @GET("forecast")
    suspend fun obtenerClima(
        @Query("latitude") latitud: Double,
        @Query("longitude") longitud: Double,
        @Query("current") variables: String,
        @Query("timezone") zonaHoraria: String
    ): OpenMeteoResponse
}
