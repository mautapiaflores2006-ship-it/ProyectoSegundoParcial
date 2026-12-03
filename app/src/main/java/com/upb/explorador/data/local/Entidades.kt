package com.upb.explorador.data.local

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.Relation

@Entity(tableName = "registro_clima")
data class RegistroClimaEntity(
    @PrimaryKey(autoGenerate = true) @ColumnInfo(name = "id_clima") val idClima: Long = 0,
    val temperatura: Double,
    val humedad: Int,
    @ColumnInfo(name = "velocidad_viento") val velocidadViento: Double,
    @ColumnInfo(name = "zona_horaria") val zonaHoraria: String,
    @ColumnInfo(name = "fecha_hora") val fechaHora: String
)

@Entity(tableName = "raza_perro")
data class RazaPerroEntity(
    @PrimaryKey(autoGenerate = true) @ColumnInfo(name = "id_raza") val idRaza: Long = 0,
    @ColumnInfo(name = "nombre_raza") val nombreRaza: String
)

@Entity(
    tableName = "subraza_perro",
    foreignKeys = [
        ForeignKey(
            entity = RazaPerroEntity::class,
            parentColumns = ["id_raza"],
            childColumns = ["id_raza"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("id_raza")]
)
data class SubrazaPerroEntity(
    @PrimaryKey(autoGenerate = true) @ColumnInfo(name = "id_subraza") val idSubraza: Long = 0,
    @ColumnInfo(name = "nombre_subraza") val nombreSubraza: String,
    @ColumnInfo(name = "id_raza") val idRaza: Long
)

@Entity(tableName = "dato_gato")
data class DatoGatoEntity(
    @PrimaryKey(autoGenerate = true) @ColumnInfo(name = "id_dato") val idDato: Long = 0,
    val texto: String,
    @ColumnInfo(name = "fecha_consulta") val fechaConsulta: String
)

data class RazaConSubrazas(
    @Embedded val raza: RazaPerroEntity,
    @Relation(parentColumn = "id_raza", entityColumn = "id_raza")
    val subrazas: List<SubrazaPerroEntity>
)
