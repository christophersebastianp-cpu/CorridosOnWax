package com.example.practica8_vinilos.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.practica8_vinilos.data.FavoriteVinyl
import com.example.practica8_vinilos.data.VinylDatabase
import com.example.practica8_vinilos.screens.Vinyl
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * PASO 6: Crear el ViewModel
 * 6.1: Crear el paquete viewmodel
 * 6.2: Crear el archivo FavoritesViewModel.kt
 */

// Usamos AndroidViewModel porque necesitamos el "contexto" de la aplicación para abrir la base de datos
class FavoritesViewModel(application: Application) : AndroidViewModel(application) {

    // Conectamos con la base de datos
    private val database = VinylDatabase.getDatabase(application)
    private val dao = database.vinylDao()

    // Lista en tiempo real de favoritos
    // Esta variable 'favorites' siempre tendrá la lista más actual de la base de datos.
    // La pantalla se "suscribirá" a esta lista para actualizarse sola.
    val favorites: StateFlow<List<FavoriteVinyl>> = dao.getAllFavorites()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // FUNCIÓN 1: AGREGAR (CREATE)
    // Recibe un vinilo del catálogo y lo guarda en la BD
    fun addFavorite(vinyl: Vinyl) {
        viewModelScope.launch {
            val newFavorite = FavoriteVinyl(
                artist = vinyl.artist,
                album = vinyl.album,
                price = vinyl.price,
                imageRes = vinyl.imageRes
            )
            dao.insert(newFavorite)
        }
    }

    // FUNCIÓN 2: ELIMINAR (DELETE)
    fun removeFavorite(favorite: FavoriteVinyl) {
        viewModelScope.launch {
            dao.delete(favorite)
        }
    }

    /**
     * FASE 2: La Lógica (Los Cerebros de la App)
     * 2.1: Actualizar FavoritesViewModel.kt y agregar funcion de eliminar
     */
    // FUNCIÓN 3: MODIFICAR NOTA (UPDATE)
    // Recibe el favorito y el nuevo texto de la nota
    fun updateFavoriteComment(favorite: FavoriteVinyl, newComment: String) {
        viewModelScope.launch {
            // Creamos una copia con el comentario nuevo y le decimos a la BD que actualice
            val updatedVinyl = favorite.copy(comment = newComment)
            dao.update(updatedVinyl)
        }
    }
}