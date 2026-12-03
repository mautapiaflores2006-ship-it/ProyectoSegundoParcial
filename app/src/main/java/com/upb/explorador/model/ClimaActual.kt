package com.upb.explorador.model

data class ClimaActual(
    val temperatura: Double,
    val humedad: Int,
    val velocidadViento: Double,
    val zonaHoraria: String,
    val fechaHora: String
)
