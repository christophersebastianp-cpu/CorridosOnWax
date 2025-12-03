package com.example.practica8_vinilos.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/**
 * PASO 3: Crear el DAO (El Intermediario)
 * 2.1. Crear el archivo VinylDao.kt
 */

// @Dao le dice a Room: "Aquí están las instrucciones para usar la base de datos"
@Dao
interface VinylDao {

    // 1. Obtener todos los favoritos
    // Devuelve un 'Flow'. Esto es magia: si agregas un favorito nuevo,
    // la lista en pantalla se actualiza SOLA en tiempo real.
    @Query("SELECT * from favorite_vinyls ORDER BY artist ASC")
    fun getAllFavorites(): Flow<List<FavoriteVinyl>>

    // 2. Obtener un favorito por nombre de álbum
    @Query("SELECT * from favorite_vinyls WHERE album = :albumName")
    fun getFavoriteByAlbum(albumName: String): Flow<FavoriteVinyl?>

    // 3. Insertar (Guardar)
    // suspend: significa que se hace en segundo plano para no congelar la app
    // OnConflictStrategy.IGNORE: Si ya existe, no hace nada (o puedes usar REPLACE para actualizar)
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(item: FavoriteVinyl)

    // 4. Borrar
    @Delete
    suspend fun delete(item: FavoriteVinyl)

    /**
     * FASE 1: Actualizar la Base de Datos (Backend)
     * 1.2: Actualizar el DAO
     * Agregamos la orden de @Update para guardar las notas modificadas.
     */
    @Update // <-- Para guardar los cambios de la nota
    suspend fun update(item: FavoriteVinyl)
}