package com.example.practica8_vinilos.screens

// DECLARACION GLOBAL DE LAS VARIABLES PARA VINIL, ARTISTA Y SECCION
data class Vinyl(val artist: String, val album: String, val price: String, val imageRes: Int)

data class Artist(val name: String, val imageRes: Int)

// ¡¡ESTA ES LA QUE TE FALTA!! 👇
data class ArtistSection(val artistName: String, val albums: List<Vinyl>)