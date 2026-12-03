package com.upb.explorador.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ClimaDao {
    @Query("SELECT * FROM registro_clima ORDER BY id_clima DESC LIMIT 1")
    fun observarUltimo(): Flow<RegistroClimaEntity?>

    @Insert
    suspend fun insertar(registro: RegistroClimaEntity)
}
