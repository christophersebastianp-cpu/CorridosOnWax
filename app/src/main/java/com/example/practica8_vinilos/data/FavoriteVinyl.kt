package com.example.practica8_vinilos.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * PASO 2: Crear la Entidad (La Tabla de Datos)
 * 2.1. Crear el archivo FavoriteVinyl.kt
 */
// @Entity le dice a Room: "Crea una tabla en la base de datos con este nombre"
@Entity(tableName = "favorite_vinyls")
data class FavoriteVinyl(
    // @PrimaryKey le dice a Room: "Este es el ID único de cada fila"
    // autoGenerate = true significa que la base de datos inventará el número (1, 2, 3...)
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    // Estas son las columnas de la tabla
    val artist: String,
    val album: String,
    val price: String,
    val imageRes: Int, // Guardamos el ID de la imagen (ej. R.drawable.genesis)

    /**
     * FASE 1: Actualizar la Base de Datos (Backend)
     * 1.1: Actualizar la Tabla (Entity) y agregar el campo comment
     */
    val comment: String = "" // <-- Nuevo campo para la nota personal
)