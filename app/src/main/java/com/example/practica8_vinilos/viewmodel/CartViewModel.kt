package com.example.practica8_vinilos.viewmodel

import androidx.lifecycle.ViewModel
import com.example.practica8_vinilos.screens.Vinyl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
/**
 * FASE 2: La Lógica (Los Cerebros de la App)
 * 2.2: Crear el CartViewModel.kt (NUEVO)
 */
class CartViewModel : ViewModel() {

    // Lista privada (solo modificable aquí dentro)
    private val _cartItems = MutableStateFlow<List<Vinyl>>(emptyList())

    // Lista pública (para que las pantallas la lean)
    val cartItems = _cartItems.asStateFlow()

    // Agregar al carrito
    fun addToCart(vinyl: Vinyl) {
        _cartItems.update { currentList ->
            currentList + vinyl
        }
    }

    // Quitar del carrito
    fun removeFromCart(vinyl: Vinyl) {
        _cartItems.update { currentList ->
            // Buscamos el índice para borrar solo uno (por si agregaste 2 iguales)
            val index = currentList.indexOf(vinyl)
            if (index != -1) {
                val newList = currentList.toMutableList()
                newList.removeAt(index)
                newList
            } else {
                currentList
            }
        }
    }

    // --- NUEVA FUNCIÓN: VACIAR CARRITO ---
    fun clearCart() {
        _cartItems.value = emptyList()
    }

    // Calcular total (Suma los precios)
    fun calculateTotal(): Double {
        return _cartItems.value.sumOf {
            // Convertimos "$132.00" a número 132.00
            val priceClean = it.price.replace("$", "").replace(",", "")
            priceClean.toDoubleOrNull() ?: 0.0
        }
    }
}