package com.example.proyectohotel

data class Hotel(
    val nombre: String,
    val descripcion: String,
    val estrellas: Int,
    val precio: String,
    val imagenes: List<Int>
)