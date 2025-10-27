package com.example.proyectohotel

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HotelesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hoteles)

        // Configurar toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbarHoteles)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // Recibir el nombre de la ciudad desde el Intent
        val ciudad = intent.getStringExtra("CIUDAD") ?: "Lima"

        // Configurar título dinámico
        val tvTitulo = findViewById<TextView>(R.id.tvTituloDepartamento)
        tvTitulo.text = "HOTELES en ${ciudad.uppercase()}"

        // Obtener lista de hoteles según la ciudad
        val hoteles = obtenerHotelesPorCiudad(ciudad)

        // Configurar RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewHoteles)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = HotelAdapter(hoteles)
    }

    // ✏️ AQUÍ EDITAS LOS HOTELES Y SUS DESCRIPCIONES PARA CADA CIUDAD
    private fun obtenerHotelesPorCiudad(ciudad: String): List<Hotel> {
        return when (ciudad.uppercase()) {
            "LIMA" -> listOf(
                Hotel(
                    "Costa del Sol Wyndham Lima",
                    "Las habitaciones del hotel han sido pensadas y decoradas para recrear el señorío y la elegancia republicana de Lima",
                    5,
                    "Precio por noche: S/. 350",
                    R.drawable.lima
                ),
                Hotel(
                    "Miraflores Park Hotel",
                    "Hotel de lujo con vista al mar en el exclusivo distrito de Miraflores. Servicio de primera clase.",
                    5,
                    "Precio por noche: S/. 450",
                    R.drawable.lima
                ),
                Hotel(
                    "Hotel B Lima",
                    "Boutique hotel en Barranco, combina arquitectura colonial con diseño moderno y arte contemporáneo.",
                    4,
                    "Precio por noche: S/. 280",
                    R.drawable.lima
                ),
                Hotel(
                    "JW Marriott Lima",
                    "Ubicado frente al Malecón de Miraflores, ofrece espectaculares vistas al Océano Pacífico.",
                    5,
                    "Precio por noche: S/. 420",
                    R.drawable.lima
                ),
                Hotel(
                    "Casa Andina Premium Miraflores",
                    "Hotel moderno con excelente ubicación en el corazón de Miraflores, cerca de restaurantes y tiendas.",
                    4,
                    "Precio por noche: S/. 250",
                    R.drawable.lima
                )
            )

            "AREQUIPA" -> listOf(
                Hotel(
                    "Costa del Sol Wyndham Arequipa",
                    "Las habitaciones del hotel han sido pensadas y decoradas para recrear el señorío y la elegancia republicana de Arequipa",
                    5,
                    "Precio por noche: S/. 280",
                    R.drawable.arequipa
                ),
                Hotel(
                    "Casa Andina Standard Arequipa",
                    "Casa Andina Standard Arequipa se encuentra en Calle Jerusalem, Arequipa. También está a solo 5 minutos en auto de la Plaza de Armas de Arequipa.",
                    4,
                    "Precio por noche: S/. 180",
                    R.drawable.arequipa
                ),
                Hotel(
                    "LE FOYER",
                    "A solo dos cuadras de la Plaza de Armas y a una cuadra del Convento de Santa Catalina. Nuestras habitaciones incluyen un delicioso desayuno Americano.",
                    4,
                    "Precio por noche: S/. 150",
                    R.drawable.arequipa
                ),
                Hotel(
                    "Katari Hotel at Plaza de Armas",
                    "Hotel boutique ubicado en plena Plaza de Armas, con habitaciones elegantes y vistas a la catedral.",
                    5,
                    "Precio por noche: S/. 320",
                    R.drawable.arequipa
                ),
                Hotel(
                    "Sonesta Hotel Arequipa",
                    "Hotel de cadena internacional con todas las comodidades modernas y excelente servicio.",
                    4,
                    "Precio por noche: S/. 220",
                    R.drawable.arequipa
                )
            )

            "ICA" -> listOf(
                Hotel(
                    "Hotel Las Dunas",
                    "Resort de lujo en el desierto de Ica, con piscinas, spa y actividades recreativas. Ideal para familias.",
                    5,
                    "Precio por noche: S/. 380",
                    R.drawable.ica
                ),
                Hotel(
                    "Viñas Queirolo Hotel",
                    "Hotel boutique rodeado de viñedos, ofrece tours de vino y pisco. Experiencia única en Ica.",
                    4,
                    "Precio por noche: S/. 220",
                    R.drawable.ica
                ),
                Hotel(
                    "Hotel Sol de Ica",
                    "Hotel céntrico y cómodo, ideal para viajeros de negocios y turistas. Cerca de la Plaza de Armas.",
                    3,
                    "Precio por noche: S/. 150",
                    R.drawable.ica
                ),
                Hotel(
                    "Desert Nights Hotel Ica",
                    "Hotel temático inspirado en el desierto, con arquitectura moderna y servicios de calidad.",
                    4,
                    "Precio por noche: S/. 260",
                    R.drawable.ica
                ),
                Hotel(
                    "Casa Hacienda San José",
                    "Hacienda colonial restaurada que ofrece una experiencia histórica con comodidades modernas.",
                    4,
                    "Precio por noche: S/. 280",
                    R.drawable.ica
                )
            )

            "TUMBES" -> listOf(
                Hotel(
                    "Costa del Sol Tumbes",
                    "Las habitaciones del hotel han sido pensadas y decoradas para recrear el señorío y la elegancia republicana de Tumbes",
                    4,
                    "Precio por noche: S/. 200",
                    R.drawable.tumbes
                ),
                Hotel(
                    "Hotel Punta Sol",
                    "Hotel frente al mar con playas privadas y excelente gastronomía marina. Perfecto para descansar.",
                    4,
                    "Precio por noche: S/. 240",
                    R.drawable.tumbes
                ),
                Hotel(
                    "Casa Andina Tumbes",
                    "Hotel moderno con todas las comodidades en el centro de Tumbes. Ideal para turismo de negocios.",
                    3,
                    "Precio por noche: S/. 160",
                    R.drawable.tumbes
                ),
                Hotel(
                    "Punta Sal Suites & Bungalows Resort",
                    "Resort exclusivo en Punta Sal con bungalows frente al mar, spa y deportes acuáticos.",
                    5,
                    "Precio por noche: S/. 420",
                    R.drawable.tumbes
                ),
                Hotel(
                    "Hospedaje Las Terrazas",
                    "Hospedaje familiar y acogedor cerca de las principales playas de Tumbes. Excelente relación calidad-precio.",
                    3,
                    "Precio por noche: S/. 120",
                    R.drawable.tumbes
                )
            )

            "CUSCO" -> listOf(
                Hotel(
                    "Belmond Hotel Monasterio",
                    "Hotel de lujo en un antiguo monasterio del siglo XVI, ubicado en el corazón del centro histórico de Cusco.",
                    5,
                    "Precio por noche: S/. 800",
                    R.drawable.cusco
                ),
                Hotel(
                    "JW Marriott El Convento Cusco",
                    "Hotel 5 estrellas en una antigua construcción colonial. Combina historia con lujo moderno.",
                    5,
                    "Precio por noche: S/. 650",
                    R.drawable.cusco
                ),
                Hotel(
                    "Casa Andina Premium Cusco",
                    "Hotel boutique cerca de la Plaza de Armas, con arquitectura colonial y servicios de primera.",
                    4,
                    "Precio por noche: S/. 320",
                    R.drawable.cusco
                ),
                Hotel(
                    "Tierra Viva Cusco Centro",
                    "Hotel moderno y acogedor en pleno centro histórico. Excelente servicio y desayuno incluido.",
                    4,
                    "Precio por noche: S/. 240",
                    R.drawable.cusco
                ),
                Hotel(
                    "Hilton Garden Inn Cusco",
                    "Hotel internacional con todas las comodidades modernas, ubicado cerca del aeropuerto.",
                    4,
                    "Precio por noche: S/. 280",
                    R.drawable.cusco
                )
            )

            else -> emptyList()
        }
    }

    // Manejar el botón de retroceso en el toolbar
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}