package com.example.practica8_vinilos.screens

import android.widget.Toast
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.practica8_vinilos.R
import com.example.practica8_vinilos.ui.theme.*
import com.example.practica8_vinilos.viewmodel.FavoritesViewModel
import com.example.practica8_vinilos.viewmodel.CartViewModel

// --- TUS DATOS DEL CATÁLOGO (Corregidos para usar las clases oficiales Vinyl y ArtistSection) ---
val catalogoData = listOf(
    ArtistSection(
        "Peso Pluma",
        listOf(
            Vinyl("PESO PLUMA", "GÉNESIS", "$132.00", R.drawable.genesis),
            Vinyl("PESO PLUMA", "ÉXODO", "$250.00", R.drawable.exodo),
            Vinyl("PESO PLUMA", "AH Y QUE?", "$199.00", R.drawable.ah_y_que)
        )
    ),
    ArtistSection(
        "Junior H",
        listOf(
            Vinyl("JUNIOR H", "SAD BOYZ 4 LIFE II", "$192.00", R.drawable.sad_boys),
            Vinyl("JUNIOR H", "MI VIDA 2", "$180.00", R.drawable.mi_vida_cigarro),
            Vinyl("JUNIOR H", "CONTINGENTE", "$175.00", R.drawable.contingente)
        )
    ),
    ArtistSection(
        "Fuerza Regida",
        listOf(
            Vinyl("FUERZA REGIDA", "111XPANTIA (DELUXE 2)", "$210.00", R.drawable._11xpantia),
            Vinyl("FUERZA REGIDA", "PA LAS BABYS Y BELIKEADA", "$200.00", R.drawable.pa_las_babys),
            Vinyl("FUERZA REGIDA", "PERO NO TE ENAMORES", "$190.00", R.drawable.pero_no_te_enamores)
        )
    ),
    ArtistSection(
        "DarthYisus",
        listOf(
            Vinyl("DARTHYISUS", "LINEA 1", "$10.00", R.drawable.yisus),
            Vinyl("DARTHYISUS", "CANTANDO CON AMOR", "$0.50", R.drawable.yisus3),
            Vinyl("DARTHYISUS", "COLABS", "$20.00", R.drawable.yisus2),
            Vinyl("DARTHYISUS", "LINEA 2", "$1.00", R.drawable.yisus4),
        )
    ),
    ArtistSection(
        "Natanel Cano",
        listOf(
            Vinyl("NATANEL CANO", "POR QUE LA DEMORA", "$180.00", R.drawable.porque_la_demora),
            Vinyl("NATANEL CANO", "NATA MONTANA", "$231.00", R.drawable.nata_montana),
            Vinyl("NATANEL CANO", "NATAKONG", "$195.00", R.drawable.natakong)
        )
    ),
    ArtistSection(
        "Tito Doble P",
        listOf(
            Vinyl("TITO DOBLE P", "INCOMODO", "$150.00", R.drawable.incomodo),
            Vinyl("TITO DOBLE P", "NADIE", "$160.00", R.drawable.nadie)
        )
    ),
    ArtistSection(
        "Luis R Conriquez",
        listOf(
            Vinyl("LUIS R CONRIQUEZ", "MENEO (VERSION DELUXE)", "$230.00", R.drawable.meneo),
            Vinyl("LUIS R CONRIQUEZ", "CORRIDOS BÉLICOS, VOL. 4", "$200.00", R.drawable.corridos_belicos_vol4),
            Vinyl("LUIS R CONRIQUEZ", "CORRIDOS BÉLICOS, VOL. 3", "$195.00", R.drawable.corridos_belicos_vol3)
        )
    )
)

@Composable
fun CatalogoScreen(
    cartViewModel: CartViewModel, // Recibimos el Carrito desde MainActivity
    favoritesViewModel: FavoritesViewModel = viewModel() // Inyectamos Favoritos aquí
) {
    var searchText by remember { mutableStateOf("") }
    val context = LocalContext.current // Para notificaciones
    val filters = listOf("Género", "Nuevos", "Precio")

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Barra de Búsqueda
        item {
            SearchBar(
                searchText = searchText,
                onSearchChange = { searchText = it },
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        // Botones de Filtro
        item {
            FilterButtonRow(filters = filters)
        }

        // Filtrado de la lista
        val filteredList = catalogoData.filter { section ->
            section.artistName.contains(searchText, ignoreCase = true) ||
                    section.albums.any { it.album.contains(searchText, ignoreCase = true) }
        }

        // Generar secciones
        items(filteredList) { section ->
            ArtistAlbumSection(
                section = section,
                onAddFavorite = { vinyl ->
                    // Lógica: Agregar a BD Favoritos
                    favoritesViewModel.addFavorite(vinyl)
                    Toast.makeText(context, "Guardado en favoritos", Toast.LENGTH_SHORT).show()
                },
                onAddToCart = { vinyl ->
                    // Lógica: Agregar al Carrito
                    cartViewModel.addToCart(vinyl)
                    Toast.makeText(context, "Agregado al carrito", Toast.LENGTH_SHORT).show()
                }
            )
        }
    }
}

@Composable
fun SearchBar(
    searchText: String,
    onSearchChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = searchText,
        onValueChange = onSearchChange,
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp),
        placeholder = { Text("Buscar álbum o artista...", color = TextGray) },
        leadingIcon = { Icon(Icons.Default.Search, "Buscar", tint = TextGray) },
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = SurfaceDark,
            unfocusedContainerColor = SurfaceDark,
            disabledContainerColor = SurfaceDark,
            focusedBorderColor = PrimaryGreen,
            unfocusedBorderColor = Color.Transparent,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            cursorColor = PrimaryGreen
        ),
        singleLine = true
    )
}

@Composable
fun FilterButtonRow(filters: List<String>) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(filters) { filter ->
            Button(
                onClick = { /* Filtro visual */ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryGreen,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(filter, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun ArtistAlbumSection(
    section: ArtistSection,
    onAddFavorite: (Vinyl) -> Unit,
    onAddToCart: (Vinyl) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Encabezado (Nombre Artista)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = section.artistName,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Ver todos >",
                color = PrimaryGreen,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Lista Horizontal de Álbumes
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(section.albums) { album ->
                VinylCard(
                    vinyl = album,
                    onFavoriteClick = { onAddFavorite(album) },
                    onAddToCartClick = { onAddToCart(album) }
                )
            }
        }
    }
}

@Composable
fun VinylCard(
    vinyl: Vinyl,
    onFavoriteClick: () -> Unit,
    onAddToCartClick: () -> Unit
) {
    Card(
        modifier = Modifier.width(160.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark)
    ) {
        Column {
            Box {
                Image(
                    painter = painterResource(id = vinyl.imageRes),
                    contentDescription = vinyl.album,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                        .background(Color.DarkGray)
                )
                // BOTÓN FAVORITO (CORAZÓN)
                IconButton(
                    onClick = onFavoriteClick,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.FavoriteBorder,
                        contentDescription = "Fav",
                        tint = Color.White,
                        modifier = Modifier
                            .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(50))
                            .padding(4.dp)
                    )
                }
            }
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = vinyl.artist,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1
                )
                Text(
                    text = vinyl.album,
                    fontSize = 12.sp,
                    color = TextGray,
                    maxLines = 1
                )
                Text(
                    text = vinyl.price,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(top = 8.dp)
                )
                // BOTÓN AGREGAR AL CARRITO
                Button(
                    onClick = onAddToCartClick,
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Agregar", color = Color.Black, fontSize = 12.sp)
                }
            }
        }
    }
}