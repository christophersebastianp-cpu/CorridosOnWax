package com.example.practica8_vinilos.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * PASO 4: La Base de Datos (VinylDatabase.kt)
 */
// 1. ANOTACIÓN @Database:
//    - entities: Lista de tablas (en este caso solo una: FavoriteVinyl).
//    - version: Versión de la base de datos (empieza en 2).
//    - exportSchema: false (para no guardar historial de esquemas por ahora).

/**
 * FASE 1: Actualizar la Base de Datos (Backend)
 * 1.3: Actualizar la Base de Datos
 * Subimos la versión a 2 porque cambiamos la tabla.
 */
@Database(entities = [FavoriteVinyl::class], version = 2, exportSchema = false)
abstract class VinylDatabase : RoomDatabase() {

    // 2. DAO ABSTRACTO:
    //    Room se encarga de generar el código para esta función automáticamente.
    abstract fun vinylDao(): VinylDao

    // 3. SINGLETON (Companion Object):
    //    Esto asegura que solo exista UNA instancia de la base de datos abierta
    //    al mismo tiempo, para evitar problemas de rendimiento.
    companion object {
        @Volatile
        private var Instance: VinylDatabase? = null

        fun getDatabase(context: Context): VinylDatabase {
            // Si la instancia ya existe, la devolvemos.
            // Si es null, entramos al bloque 'synchronized' para crearla.
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    VinylDatabase::class.java,
                    "vinilos_database" // Nombre del archivo de la BD en el celular
                )
                    /**
                     * fallbackToDestructiveMigration():
                     * Si cambias la versión de la BD (ej. de v1 a v2), Room borrará
                     * todos los datos y empezará de cero. Esto es útil mientras desarrollas,
                     * pero en una app real necesitarías una estrategia de migración.
                     */
                    .fallbackToDestructiveMigration() // Borra y crea de nuevo si cambia la versión
                    .build()
                    .also { Instance = it }
            }
        }
    }
}