package com.example.practica8_vinilos

import android.app.Application
import com.example.practica8_vinilos.data.VinylDatabase

/**
 * PASO 5: Configurar la Clase de Aplicación
 * 5.1: Crear el archivo VinylsApplication.kt
 */

// Esta clase se ejecuta ANTES que cualquier pantalla.
class VinylsApplication : Application() {

    // "lazy" significa que la base de datos solo se creará cuando realmente la necesitemos,
    // ahorrando memoria al inicio.
    val database by lazy { VinylDatabase.getDatabase(this) }
}