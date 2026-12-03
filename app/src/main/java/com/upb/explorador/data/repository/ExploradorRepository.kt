package com.upb.explorador.data.repository

import androidx.room.withTransaction
import com.upb.explorador.data.aEntidad
import com.upb.explorador.data.aModelo
import com.upb.explorador.data.local.AppDatabase
import com.upb.explorador.data.local.SubrazaPerroEntity
import com.upb.explorador.data.remote.CatFactsApiClient
import com.upb.explorador.data.remote.DogCeoApiClient
import com.upb.explorador.data.remote.OpenMeteoApiClient
import com.upb.explorador.model.ClimaActual
import com.upb.explorador.model.DatoGato
import com.upb.explorador.model.RazaPerro
import com.upb.explorador.util.Resultado
import com.upb.explorador.util.llamarApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ExploradorRepository(
    private val db: AppDatabase,
    private val openMeteo: OpenMeteoApiClient = OpenMeteoApiClient(),
    private val dogCeo: DogCeoApiClient = DogCeoApiClient(),
    private val catFacts: CatFactsApiClient = CatFactsApiClient()
) {
    private val climaDao = db.climaDao()
    private val razaDao = db.razaDao()
    private val gatoDao = db.gatoDao()

    fun observarClima(): Flow<ClimaActual?> =
        climaDao.observarUltimo().map { it?.aModelo() }

    fun observarRazas(): Flow<List<RazaPerro>> =
        razaDao.observarRazas().map { lista -> lista.map { it.aModelo() } }

    fun observarDatosGato(): Flow<List<DatoGato>> =
        gatoDao.observarTodos().map { lista -> lista.map { it.aModelo() } }

    suspend fun obtenerClima(): Resultado<ClimaActual> = llamarApi {
        val clima = openMeteo.obtenerClima()
        climaDao.insertar(clima.aEntidad())
        clima
    }

    suspend fun obtenerRazas(): Resultado<List<RazaPerro>> = llamarApi {
        val razas = dogCeo.obtenerRazas()
        check(razas.isNotEmpty()) { "La API no devolvió razas" }
        db.withTransaction {
            razaDao.borrarTodas()
            razas.forEach { raza ->
                val idRaza = razaDao.insertarRaza(raza.aEntidad())
                razaDao.insertarSubrazas(
                    raza.subrazas.map { SubrazaPerroEntity(nombreSubraza = it, idRaza = idRaza) }
                )
            }
        }
        razas
    }

    suspend fun obtenerDatosGato(): Resultado<List<DatoGato>> = llamarApi {
        val datos = catFacts.obtenerDatos()
        check(datos.isNotEmpty()) { "La API no devolvió datos" }
        db.withTransaction {
            gatoDao.borrarTodos()
            gatoDao.insertarTodos(datos.map { it.aEntidad() })
        }
        datos
    }
}
