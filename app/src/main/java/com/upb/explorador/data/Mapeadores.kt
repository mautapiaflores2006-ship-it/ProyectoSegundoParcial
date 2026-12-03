package com.upb.explorador.data

import com.upb.explorador.data.local.DatoGatoEntity
import com.upb.explorador.data.local.RazaConSubrazas
import com.upb.explorador.data.local.RazaPerroEntity
import com.upb.explorador.data.local.RegistroClimaEntity
import com.upb.explorador.data.remote.GatosResponse
import com.upb.explorador.data.remote.OpenMeteoResponse
import com.upb.explorador.data.remote.RazasResponse
import com.upb.explorador.model.ClimaActual
import com.upb.explorador.model.DatoGato
import com.upb.explorador.model.RazaPerro

fun OpenMeteoResponse.aClimaActual(): ClimaActual {
    val actual = checkNotNull(current) { "Respuesta de clima sin datos actuales" }
    return ClimaActual(
        temperatura = checkNotNull(actual.temperatura),
        humedad = checkNotNull(actual.humedad),
        velocidadViento = checkNotNull(actual.velocidadViento),
        zonaHoraria = timezone.orEmpty(),
        fechaHora = checkNotNull(actual.time)
    )
}

fun RazasResponse.aRazas(): List<RazaPerro> =
    message.orEmpty()
        .map { (nombre, subrazas) -> RazaPerro(nombre = nombre, subrazas = subrazas) }
        .sortedBy { it.nombre }

fun GatosResponse.aDatosGato(fechaConsulta: String): List<DatoGato> =
    data.orEmpty().mapNotNull { dto ->
        dto.fact?.let { DatoGato(texto = it, fechaConsulta = fechaConsulta) }
    }

fun RegistroClimaEntity.aModelo(): ClimaActual =
    ClimaActual(
        temperatura = temperatura,
        humedad = humedad,
        velocidadViento = velocidadViento,
        zonaHoraria = zonaHoraria,
        fechaHora = fechaHora
    )

fun ClimaActual.aEntidad(): RegistroClimaEntity =
    RegistroClimaEntity(
        temperatura = temperatura,
        humedad = humedad,
        velocidadViento = velocidadViento,
        zonaHoraria = zonaHoraria,
        fechaHora = fechaHora
    )

fun RazaConSubrazas.aModelo(): RazaPerro =
    RazaPerro(
        nombre = raza.nombreRaza,
        subrazas = subrazas.map { it.nombreSubraza }.sorted()
    )

fun RazaPerro.aEntidad(): RazaPerroEntity = RazaPerroEntity(nombreRaza = nombre)

fun DatoGatoEntity.aModelo(): DatoGato = DatoGato(texto = texto, fechaConsulta = fechaConsulta)

fun DatoGato.aEntidad(): DatoGatoEntity = DatoGatoEntity(texto = texto, fechaConsulta = fechaConsulta)
