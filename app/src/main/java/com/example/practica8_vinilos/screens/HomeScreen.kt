package com.example.practica8_vinilos.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
import com.example.practica8_vinilos.ui.theme.PrimaryGreen
import com.example.practica8_vinilos.ui.theme.SurfaceDark
import com.example.practica8_vinilos.ui.theme.TextGray
import com.example.practica8_vinilos.viewmodel.CartViewModel
import com.example.practica8_vinilos.viewmodel.FavoritesViewModel

// --- Listas simuladas (Datos fijos) ---
val novedadesList = listOf(
    Vinyl("PESO PLUMA", "GÉNESIS", "$132.00", R.drawable.genesis),
    Vinyl("NATANAEL CANO", "NATA MONTANA", "$231.00", R.drawable.nata_montana),
    Vinyl("JUNIOR H", "SAD BOYZ 4 LIFE II", "$192.00", R.drawable.sad_boys),
    Vinyl("TITO DOBLE P", "INCOMODO", "$150.00", R.drawable.incomodo)
)

val artistasList = listOf(
    Artist("JUNIOR H", R.drawable.junior_h),
    Artist("FUERZA REGIDA", R.drawable.fuerza_regida),
    Artist("PESO PLUMA", R.drawable.peso_deidad),
    Artist("NATANAEL CANO", R.drawable.nata)
)

@Composable
fun HomeScreen(
    cartViewModel: CartViewModel, // Recibimos el Carrito
    favoritesViewModel: FavoritesViewModel = viewModel() // Inyectamos Favoritos
) {
    val context = LocalContext.current // Para notificaciones

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Sección 1: Novedades de hoy
        item {
            SectionTitle(title = "Novedades de hoy", subtitle = "Lo más nuevo en corridos on wax.")
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(top = 16.dp)
            ) {
                items(novedadesList) { vinyl ->
                    VinylCardHome(
                        vinyl = vinyl,
                        onAddFavorite = {
                            favoritesViewModel.addFavorite(vinyl)
                            Toast.makeText(context, "Guardado en favoritos", Toast.LENGTH_SHORT).show()
                        },
                        onAddToCart = {
                            cartViewModel.addToCart(vinyl)
                            Toast.makeText(context, "Agregado al carrito", Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }
        }

        // Sección 2: Artistas Destacados
        item {
            SectionTitle(title = "Artistas Destacados")
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(top = 16.dp)
            ) {
                items(artistasList) { artist ->
                    ArtistCardHome(artist = artist)
                }
            }
        }
    }
}

@Composable
fun SectionTitle(title: String, subtitle: String? = null) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        if (subtitle != null) {
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = TextGray
            )
        }
    }
}

@Composable
fun VinylCardHome(
    vinyl: Vinyl,
    onAddFavorite: () -> Unit,
    onAddToCart: () -> Unit
) {
    Card(
        modifier = Modifier.width(160.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark)
    ) {
        Column {
            // Imagen con botón de Favorito encima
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
                // Botón Corazón
                IconButton(
                    onClick = onAddFavorite,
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
                // Botón Carrito Funcional
                Button(
                    onClick = onAddToCart,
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

@Composable
fun ArtistCardHome(artist: Artist) {
    Card(
        modifier = Modifier.width(160.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark)
    ) {
        Column {
            Image(
                painter = painterResource(id = artist.imageRes),
                contentDescription = artist.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                    .background(Color.DarkGray)
            )
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = artist.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Button(
                    onClick = { /* Info solo visual */ },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray),
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Info", color = Color.White, fontSize = 12.sp)
                }
            }
        }
    }
}