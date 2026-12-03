package com.upb.explorador.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface GatoDao {
    @Query("SELECT * FROM dato_gato ORDER BY id_dato ASC")
    fun observarTodos(): Flow<List<DatoGatoEntity>>

    @Insert
    suspend fun insertarTodos(datos: List<DatoGatoEntity>)

    @Query("DELETE FROM dato_gato")
    suspend fun borrarTodos()
}
