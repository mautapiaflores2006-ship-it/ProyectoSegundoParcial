package com.upb.explorador.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface RazaDao {
    @Transaction
    @Query("SELECT * FROM raza_perro ORDER BY nombre_raza ASC")
    fun observarRazas(): Flow<List<RazaConSubrazas>>

    @Insert
    suspend fun insertarRaza(raza: RazaPerroEntity): Long

    @Insert
    suspend fun insertarSubrazas(subrazas: List<SubrazaPerroEntity>)

    @Query("DELETE FROM raza_perro")
    suspend fun borrarTodas()
}
