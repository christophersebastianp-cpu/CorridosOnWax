package com.example.practica8_vinilos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.practica8_vinilos.ui.theme.Practica8_VinilosTheme
import kotlinx.coroutines.launch
import com.example.practica8_vinilos.screens.*
import com.example.practica8_vinilos.ui.theme.BackgroundDark
import com.example.practica8_vinilos.ui.theme.DarkBackground
import com.example.practica8_vinilos.viewmodel.CartViewModel

/**
 * PASO 8: Actualizar el Menú Principal (MainActivity)
 */

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica8_VinilosTheme {
                MainScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    // ViewModel compartido
    val cartViewModel: CartViewModel = viewModel()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val title = when (currentRoute) {
        "home" -> "CorridosOnWax"
        "artistas" -> "Artistas"
        "catalogo" -> "Catálogo"
        "carrito" -> "Mi Carrito"
        "favoritos" -> "Mis Favoritos"
        else -> "CorridosOnWax"
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = DarkBackground,
                modifier = Modifier.width(280.dp)
            ) {
                Text(
                    "CorridosOnWax",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(16.dp)
                )
                Divider(modifier = Modifier.padding(horizontal = 16.dp))
                Spacer(Modifier.height(16.dp))

                NavigationDrawerItem(
                    label = { Text("Inicio") },
                    selected = currentRoute == "home",
                    icon = { Icon(Icons.Default.Home, "Inicio") },
                    onClick = {
                        navController.navigate("home") { popUpTo(0) }
                        scope.launch { drawerState.close() }
                    },
                    colors = NavigationDrawerItemDefaults.colors(selectedContainerColor = MaterialTheme.colorScheme.primary)
                )

                NavigationDrawerItem(
                    label = { Text("Artistas") },
                    selected = currentRoute == "artistas",
                    icon = { Icon(Icons.Default.Person, "Artistas") },
                    onClick = {
                        navController.navigate("artistas")
                        scope.launch { drawerState.close() }
                    },
                    colors = NavigationDrawerItemDefaults.colors(selectedContainerColor = MaterialTheme.colorScheme.primary)
                )

                NavigationDrawerItem(
                    label = { Text("Catálogo") },
                    selected = currentRoute == "catalogo",
                    icon = { Icon(Icons.Default.List, "Catálogo") },
                    onClick = {
                        navController.navigate("catalogo")
                        scope.launch { drawerState.close() }
                    },
                    colors = NavigationDrawerItemDefaults.colors(selectedContainerColor = MaterialTheme.colorScheme.primary)
                )

                NavigationDrawerItem(
                    label = { Text("Favoritos") },
                    selected = currentRoute == "favoritos",
                    icon = { Icon(Icons.Default.Favorite, "Favoritos") },
                    onClick = {
                        navController.navigate("favoritos")
                        scope.launch { drawerState.close() }
                    },
                    colors = NavigationDrawerItemDefaults.colors(selectedContainerColor = MaterialTheme.colorScheme.primary)
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(title) },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, "Menu")
                        }
                    },
                    actions = {
                        if (currentRoute != "carrito") {
                            IconButton(onClick = { navController.navigate("carrito") }) {
                                Icon(Icons.Filled.ShoppingCart, "Carrito")
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background,
                        titleContentColor = MaterialTheme.colorScheme.onBackground,
                        navigationIconContentColor = MaterialTheme.colorScheme.onBackground,
                        actionIconContentColor = MaterialTheme.colorScheme.onBackground
                    )
                )
            }
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                NavHost(navController = navController, startDestination = "home") {

                    // --- CAMBIO AQUÍ: Pasamos el cartViewModel a HomeScreen ---
                    composable("home") {
                        HomeScreen(cartViewModel = cartViewModel)
                    }

                    composable("artistas") { ArtistasScreen() }

                    composable("catalogo") {
                        CatalogoScreen(cartViewModel = cartViewModel)
                    }

                    composable("carrito") {
                        CarritoScreen(cartViewModel = cartViewModel)
                    }

                    composable("favoritos") { FavoritesScreen() }
                }
            }
        }
    }
}