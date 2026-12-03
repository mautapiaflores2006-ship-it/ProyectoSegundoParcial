package com.upb.explorador.data.remote

import com.google.gson.annotations.SerializedName

data class OpenMeteoResponse(
    val timezone: String?,
    val current: ClimaActualDto?
)

data class ClimaActualDto(
    val time: String?,
    @SerializedName("temperature_2m") val temperatura: Double?,
    @SerializedName("relative_humidity_2m") val humedad: Int?,
    @SerializedName("wind_speed_10m") val velocidadViento: Double?
)

data class RazasResponse(
    val message: Map<String, List<String>>?,
    val status: String?
)

data class GatosResponse(
    val data: List<DatoGatoDto>?
)

data class DatoGatoDto(
    val fact: String?,
    val length: Int?
)
