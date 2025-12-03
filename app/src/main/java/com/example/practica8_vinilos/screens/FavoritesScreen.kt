package com.example.practica8_vinilos.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.practica8_vinilos.data.FavoriteVinyl
import com.example.practica8_vinilos.ui.theme.SurfaceDark
import com.example.practica8_vinilos.ui.theme.TextGray
import com.example.practica8_vinilos.viewmodel.FavoritesViewModel

/**
 * PASO 7: Crear la Pantalla de Favoritos (UI)
 * 7.1: Crear el archivo FavoritesScreen.kt
 */

@Composable
fun FavoritesScreen(viewModel: FavoritesViewModel = viewModel()) {
    val favoritesList by viewModel.favorites.collectAsState()

    // Estados para el diálogo de Editar Nota
    var showEditDialog by remember { mutableStateOf(false) }
    var selectedVinyl by remember { mutableStateOf<FavoriteVinyl?>(null) }
    var noteText by remember { mutableStateOf("") }

    // Estados para el diálogo de Confirmar Borrado
    var showDeleteDialog by remember { mutableStateOf(false) }
    var vinylToDelete by remember { mutableStateOf<FavoriteVinyl?>(null) }

    // --- DIÁLOGO MODIFICAR (UPDATE) ---
    if (showEditDialog && selectedVinyl != null) {
        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("Nota Personal xd") },
            text = {
                Column {
                    Text("Agrega una nota para ${selectedVinyl?.album}:")
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = noteText,
                        onValueChange = { noteText = it },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    // AQUÍ CUMPLIMOS CON "MODIFICAR"
                    viewModel.updateFavoriteComment(selectedVinyl!!, noteText)
                    showEditDialog = false
                }) {
                    Text("Guardar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) { Text("Cancelar") }
            }
        )
    }

    // --- DIÁLOGO ELIMINAR (DELETE) ---
    if (showDeleteDialog && vinylToDelete != null) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("¿Eliminar de favoritos?") },
            text = { Text("Vas a borrar ${vinylToDelete?.album} de tu lista.") },
            confirmButton = {
                Button(
                    onClick = {
                        // AQUÍ CUMPLIMOS CON "ELIMINAR"
                        viewModel.removeFavorite(vinylToDelete!!)
                        showDeleteDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) {
                    Text("Eliminar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("Cancelar") }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Text(
            text = "Mis Favoritos",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (favoritesList.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.Favorite, null, tint = TextGray, modifier = Modifier.size(64.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Tu lista está vacía.", color = TextGray)
                }
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(favoritesList) { favorite ->
                    FavoriteItemCard(
                        favorite = favorite,
                        onDeleteClick = {
                            vinylToDelete = favorite
                            showDeleteDialog = true
                        },
                        onCardClick = {
                            selectedVinyl = favorite
                            noteText = favorite.comment // Cargar comentario actual
                            showEditDialog = true
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun FavoriteItemCard(
    favorite: FavoriteVinyl,
    onDeleteClick: () -> Unit,
    onCardClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clickable { onCardClick() }, // Click para editar
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = favorite.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .width(90.dp)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp))
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 12.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = favorite.album,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1
                )
                Text(
                    text = favorite.artist,
                    fontSize = 14.sp,
                    color = TextGray,
                    maxLines = 1
                )

                // AQUÍ CUMPLIMOS CON "MOSTRAR" (Mostramos la nota modificada)
                if (favorite.comment.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Coment: ${favorite.comment}",
                        fontSize = 12.sp,
                        color = Color.Yellow,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                    )
                } else {
                    Text(
                        text = "Toca para agregar nota...",
                        fontSize = 10.sp,
                        color = TextGray.copy(alpha = 0.5f)
                    )
                }
            }

            /**
             * FASE 3: Conectar la Interfaz (UI)
             * 3.1: Actualizar FavoritesScreen.kt
             * Arregarle funcionalidad al boton "Borrar"
             */

            IconButton(onClick = onDeleteClick) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Borrar",
                    tint = Color.Red
                )
            }
        }
    }
}