package com.upb.explorador.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        RegistroClimaEntity::class,
        RazaPerroEntity::class,
        SubrazaPerroEntity::class,
        DatoGatoEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun climaDao(): ClimaDao
    abstract fun razaDao(): RazaDao
    abstract fun gatoDao(): GatoDao

    companion object {
        @Volatile
        private var instancia: AppDatabase? = null

        fun obtener(context: Context): AppDatabase =
            instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "explorador.db"
                ).build().also { instancia = it }
            }
    }
}
