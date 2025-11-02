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


    private fun obtenerHotelesPorCiudad(ciudad: String): List<Hotel> {
        return when (ciudad.uppercase()) {
            "LIMA" -> listOf(
                Hotel(
                    "Costa del Sol Wyndham Lima",
                    "Las habitaciones del hotel han sido pensadas y decoradas para recrear el señorío y la elegancia republicana de Lima",
                    5,
                    "Precio por noche: S/. 350",
                    listOf(R.drawable.lima_costa_del_sol_1, R.drawable.lima_costa_del_sol_2, R.drawable.lima_costa_del_sol_3)
                ),
                Hotel(
                    "Miraflores Park Hotel",
                    "Hotel de lujo con vista al mar en el exclusivo distrito de Miraflores. Servicio de primera clase.",
                    5,
                    "Precio por noche: S/. 450",
                    listOf(R.drawable.lima_miraflores_park_1, R.drawable.lima_miraflores_park_2, R.drawable.lima_miraflores_park_3)
                ),
                Hotel(
                    "Hotel B Lima",
                    "Boutique hotel en Barranco, combina arquitectura colonial con diseño moderno y arte contemporáneo.",
                    4,
                    "Precio por noche: S/. 280",
                    listOf(R.drawable.lima_hotel_b_1, R.drawable.lima_hotel_b_2, R.drawable.lima_hotel_b_3)
                ),
                Hotel(
                    "JW Marriott Lima",
                    "Ubicado frente al Malecón de Miraflores, ofrece espectaculares vistas al Océano Pacífico.",
                    5,
                    "Precio por noche: S/. 420",
                    listOf(R.drawable.lima_jw_marriott_1, R.drawable.lima_jw_marriott_2, R.drawable.lima_jw_marriott_3)
                ),
                Hotel(
                    "Casa Andina Premium Miraflores",
                    "Hotel moderno con excelente ubicación en el corazón de Miraflores, cerca de restaurantes y tiendas.",
                    4,
                    "Precio por noche: S/. 250",
                    listOf(R.drawable.lima_casa_andina_1, R.drawable.lima_casa_andina_2, R.drawable.lima_casa_andina_3)
                )
            )
            "AREQUIPA" -> listOf(
                Hotel(
                    "Costa del Sol Wyndham Arequipa",
                    "Las habitaciones del hotel han sido pensadas y decoradas para recrear el señorío y la elegancia republicana de Arequipa",
                    5,
                    "Precio por noche: S/. 280",
                    listOf(R.drawable.arequipa_costa_del_sol_1, R.drawable.arequipa_costa_del_sol_2, R.drawable.arequipa_costa_del_sol_3)
                ),
                Hotel(
                    "Casa Andina Standard Arequipa",
                    "Casa Andina Standard Arequipa se encuentra en Calle Jerusalem, Arequipa. También está a solo 5 minutos en auto de la Plaza de Armas de Arequipa.",
                    4,
                    "Precio por noche: S/. 180",
                    listOf(R.drawable.arequipa_casa_andina_1, R.drawable.arequipa_casa_andina_2, R.drawable.arequipa_casa_andina_3)
                ),
                Hotel(
                    "LE FOYER",
                    "A solo dos cuadras de la Plaza de Armas y a una cuadra del Convento de Santa Catalina. Nuestras habitaciones incluyen un delicioso desayuno Americano.",
                    4,
                    "Precio por noche: S/. 150",
                    listOf(R.drawable.arequipa_le_foyer_1, R.drawable.arequipa_le_foyer_2, R.drawable.arequipa_le_foyer_3)
                ),
                Hotel(
                    "Katari Hotel at Plaza de Armas",
                    "Hotel boutique ubicado en plena Plaza de Armas, con habitaciones elegantes y vistas a la catedral.",
                    5,
                    "Precio por noche: S/. 320",
                    listOf(R.drawable.arequipa_katari_1, R.drawable.arequipa_katari_2, R.drawable.arequipa_katari_3)
                ),
                Hotel(
                    "Sonesta Hotel Arequipa",
                    "Hotel de cadena internacional con todas las comodidades modernas y excelente servicio.",
                    4,
                    "Precio por noche: S/. 220",
                    listOf(R.drawable.arequipa_sonesta_1, R.drawable.arequipa_sonesta_2, R.drawable.arequipa_sonesta_3)
                )
            )
            "ICA" -> listOf(
                Hotel(
                    "Hotel Las Dunas",
                    "Resort de lujo en el desierto de Ica, con piscinas, spa y actividades recreativas. Ideal para familias.",
                    5,
                    "Precio por noche: S/. 380",
                    listOf(R.drawable.ica_las_dunas_1, R.drawable.ica_las_dunas_2, R.drawable.ica_las_dunas_3)
                ),
                Hotel(
                    "Viñas Queirolo Hotel",
                    "Hotel boutique rodeado de viñedos, ofrece tours de vino y pisco. Experiencia única en Ica.",
                    4,
                    "Precio por noche: S/. 220",
                    listOf(R.drawable.ica_vinas_queirolo_1, R.drawable.ica_vinas_queirolo_2, R.drawable.ica_vinas_queirolo_3)
                ),
                Hotel(
                    "Hotel Sol de Ica",
                    "Hotel céntrico y cómodo, ideal para viajeros de negocios y turistas. Cerca de la Plaza de Armas.",
                    3,
                    "Precio por noche: S/. 150",
                    listOf(R.drawable.ica_hotel_sol_1, R.drawable.ica_hotel_sol_2, R.drawable.ica_hotel_sol_3)
                ),
                Hotel(
                    "Desert Nights Hotel Ica",
                    "Hotel temático inspirado en el desierto, con arquitectura moderna y servicios de calidad.",
                    4,
                    "Precio por noche: S/. 260",
                    listOf(R.drawable.ica_desert_nights_1, R.drawable.ica_desert_nights_2, R.drawable.ica_desert_nights_3)
                ),
                Hotel(
                    "Casa Hacienda San José",
                    "Hacienda colonial restaurada que ofrece una experiencia histórica con comodidades modernas.",
                    4,
                    "Precio por noche: S/. 280",
                    listOf(R.drawable.ica_hacienda_san_jose_1, R.drawable.ica_hacienda_san_jose_2, R.drawable.ica_hacienda_san_jose_3)
                )
            )
            "TUMBES" -> listOf(
                Hotel(
                    "Costa del Sol Tumbes",
                    "Las habitaciones del hotel han sido pensadas y decoradas para recrear el señorío y la elegancia republicana de Tumbes",
                    4,
                    "Precio por noche: S/. 200",
                    listOf(R.drawable.tumbes_costa_del_sol_1, R.drawable.tumbes_costa_del_sol_2, R.drawable.tumbes_costa_del_sol_3)
                ),
                Hotel(
                    "Hotel Punta Sol",
                    "Hotel frente al mar con playas privadas y excelente gastronomía marina. Perfecto para descansar.",
                    4,
                    "Precio por noche: S/. 240",
                    listOf(R.drawable.tumbes_punta_sol_1, R.drawable.tumbes_punta_sol_2, R.drawable.tumbes_punta_sol_3)
                ),
                Hotel(
                    "Casa Andina Tumbes",
                    "Hotel moderno con todas las comodidades en el centro de Tumbes. Ideal para turismo de negocios.",
                    3,
                    "Precio por noche: S/. 160",
                    listOf(R.drawable.tumbes_casa_andina_1, R.drawable.tumbes_casa_andina_2, R.drawable.tumbes_casa_andina_3)
                ),
                Hotel(
                    "Punta Sal Suites & Bungalows Resort",
                    "Resort exclusivo en Punta Sal con bungalows frente al mar, spa y deportes acuáticos.",
                    5,
                    "Precio por noche: S/. 420",
                    listOf(R.drawable.tumbes_punta_sal_1, R.drawable.tumbes_punta_sal_2, R.drawable.tumbes_punta_sal_3)
                ),
                Hotel(
                    "Hospedaje Las Terrazas",
                    "Hospedaje familiar y acogedor cerca de las principales playas de Tumbes. Excelente relación calidad-precio.",
                    3,
                    "Precio por noche: S/. 120",
                    listOf(R.drawable.tumbes_las_terrazas_1, R.drawable.tumbes_las_terrazas_2, R.drawable.tumbes_las_terrazas_3)
                )
            )
            "CUSCO" -> listOf(
                Hotel(
                    "Belmond Hotel Monasterio",
                    "Hotel de lujo en un antiguo monasterio del siglo XVI, ubicado en el corazón del centro histórico de Cusco.",
                    5,
                    "Precio por noche: S/. 800",
                    listOf(R.drawable.cusco_belmond_1, R.drawable.cusco_belmond_2, R.drawable.cusco_belmond_3)
                ),
                Hotel(
                    "JW Marriott El Convento Cusco",
                    "Hotel 5 estrellas en una antigua construcción colonial. Combina historia con lujo moderno.",
                    5,
                    "Precio por noche: S/. 650",
                    listOf(R.drawable.cusco_jw_marriott_1, R.drawable.cusco_jw_marriott_2, R.drawable.cusco_jw_marriott_3)
                ),
                Hotel(
                    "Casa Andina Premium Cusco",
                    "Hotel boutique cerca de la Plaza de Armas, con arquitectura colonial y servicios de primera.",
                    4,
                    "Precio por noche: S/. 320",
                    listOf(R.drawable.cusco_casa_andina_1, R.drawable.cusco_casa_andina_2, R.drawable.cusco_casa_andina_3)
                ),
                Hotel(
                    "Tierra Viva Cusco Centro",
                    "Hotel moderno y acogedor en pleno centro histórico. Excelente servicio y desayuno incluido.",
                    4,
                    "Precio por noche: S/. 240",
                    listOf(R.drawable.cusco_tierra_viva_1, R.drawable.cusco_tierra_viva_2, R.drawable.cusco_tierra_viva_3)
                ),
                Hotel(
                    "Hilton Garden Inn Cusco",
                    "Hotel internacional con todas las comodidades modernas, ubicado cerca del aeropuerto.",
                    4,
                    "Precio por noche: S/. 280",
                    listOf(R.drawable.cusco_hilton_1, R.drawable.cusco_hilton_2, R.drawable.cusco_hilton_3)
                )
            )
            else -> emptyList()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}