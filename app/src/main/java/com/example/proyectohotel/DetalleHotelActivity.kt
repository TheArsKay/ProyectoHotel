package com.example.proyectohotel

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.viewpager2.widget.ViewPager2
import android.content.Intent

class DetalleHotelActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var tvIndicador: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_hotel)

        // Configurar toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbarDetalle)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = ""

        // Recibir datos del Intent
        val nombreHotel = intent.getStringExtra("NOMBRE_HOTEL") ?: "Hotel"
        val descripcion = intent.getStringExtra("DESCRIPCION") ?: ""
        val estrellas = intent.getIntExtra("ESTRELLAS", 5)
        val ubicacion = intent.getStringExtra("UBICACION") ?: ""
        val precio = intent.getStringExtra("PRECIO") ?: "S/. 0"
        val imagenResId = intent.getIntExtra("IMAGEN", R.drawable.lima)

        // Configurar ViewPager para las imágenes
        viewPager = findViewById(R.id.viewPagerImagenes)
        tvIndicador = findViewById(R.id.tvIndicadorPagina)

        // Lista de imágenes diferentes para cada hotel
        val imagenes = obtenerImagenesHotel(nombreHotel, imagenResId)
        val adapter = ImagePagerAdapter(imagenes)
        viewPager.adapter = adapter

        // Configurar indicador de página
        tvIndicador.text = "1 / ${imagenes.size}"
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                tvIndicador.text = "${position + 1} / ${imagenes.size}"
            }
        })

        // Configurar información del hotel
        findViewById<TextView>(R.id.tvNombreHotelDetalle).text = nombreHotel
        findViewById<TextView>(R.id.tvDescripcionCompleta).text = obtenerDescripcionCompleta(nombreHotel)
        findViewById<TextView>(R.id.tvUbicacion).text = "📍 $ubicacion"

        // Configurar estrellas
        configurarEstrellas(estrellas)

        // Botón reservar
        findViewById<Button>(R.id.btnReservar).setOnClickListener {

            val intent = Intent(this, ReservaActivity::class.java)
            intent.putExtra("NOMBRE_HOTEL", nombreHotel)
            intent.putExtra("PRECIO", precio)
            startActivity(intent)
        }
    }

    private fun configurarEstrellas(estrellas: Int) {
        val stars = listOf(
            findViewById<ImageView>(R.id.starDetalle1),
            findViewById<ImageView>(R.id.starDetalle2),
            findViewById<ImageView>(R.id.starDetalle3),
            findViewById<ImageView>(R.id.starDetalle4),
            findViewById<ImageView>(R.id.starDetalle5)
        )

        stars.forEachIndexed { index, star ->
            if (index < estrellas) {
                star.setImageResource(android.R.drawable.star_big_on)
            } else {
                star.setImageResource(android.R.drawable.star_big_off)
            }
        }
    }

    // Obtener diferentes imágenes para cada hotel
    private fun obtenerImagenesHotel(nombreHotel: String, imagenBase: Int): List<Int> {
        return when {
            nombreHotel.contains("Costa del Sol", ignoreCase = true) -> {
                listOf(
                    R.drawable.lima_costa_del_sol_1,
                    R.drawable.lima_costa_del_sol_2,
                    R.drawable.lima_costa_del_sol_3
                )
            }
            nombreHotel.contains("Miraflores Park", ignoreCase = true) -> {
                listOf(
                    R.drawable.lima_miraflores_park_1,
                    R.drawable.lima_miraflores_park_2,
                    R.drawable.lima_miraflores_park_3
                )
            }
            nombreHotel.contains("Hotel B", ignoreCase = true) -> {
                listOf(
                    R.drawable.lima_hotel_b_1,
                    R.drawable.lima_hotel_b_2,
                    R.drawable.lima_hotel_b_3
                )
            }
            nombreHotel.contains("JW Marriott", ignoreCase = true) -> {
                listOf(
                    R.drawable.lima_jw_marriott_1,
                    R.drawable.lima_jw_marriott_2,
                    R.drawable.lima_jw_marriott_3
                )
            }
            nombreHotel.contains("Casa Andina", ignoreCase = true) -> {
                listOf(
                    R.drawable.lima_casa_andina_1,
                    R.drawable.lima_casa_andina_2,
                    R.drawable.lima_casa_andina_3
                )
            }
            nombreHotel.contains("Belmond", ignoreCase = true) -> {
                listOf(
                    R.drawable.cusco_belmond_1,
                    R.drawable.cusco_belmond_2,
                    R.drawable.cusco_belmond_3
                )
            }
            nombreHotel.contains("Le Foyer", ignoreCase = true) -> {
                listOf(
                    R.drawable.arequipa_le_foyer_1,
                    R.drawable.arequipa_le_foyer_2,
                    R.drawable.arequipa_le_foyer_3
                )
            }
            nombreHotel.contains("Katari", ignoreCase = true) -> {
                listOf(
                    R.drawable.arequipa_katari_1,
                    R.drawable.arequipa_katari_2,
                    R.drawable.arequipa_katari_3
                )
            }
            nombreHotel.contains("Sonesta", ignoreCase = true) -> {
                listOf(
                    R.drawable.arequipa_sonesta_1,
                    R.drawable.arequipa_sonesta_2,
                    R.drawable.arequipa_sonesta_3
                )
            }
            nombreHotel.contains("Las Dunas", ignoreCase = true) -> {
                listOf(
                    R.drawable.ica_las_dunas_1,
                    R.drawable.ica_las_dunas_2,
                    R.drawable.ica_las_dunas_3
                )
            }
            nombreHotel.contains("Viñas Queirolo", ignoreCase = true) -> {
                listOf(
                    R.drawable.ica_vinas_queirolo_1,
                    R.drawable.ica_vinas_queirolo_2,
                    R.drawable.ica_vinas_queirolo_3
                )
            }
            nombreHotel.contains("Hotel Sol", ignoreCase = true) -> {
                listOf(
                    R.drawable.ica_hotel_sol_1,
                    R.drawable.ica_hotel_sol_2,
                    R.drawable.ica_hotel_sol_3
                )
            }
            nombreHotel.contains("Desert Nights", ignoreCase = true) -> {
                listOf(
                    R.drawable.ica_desert_nights_1,
                    R.drawable.ica_desert_nights_2,
                    R.drawable.ica_desert_nights_3
                )
            }
            nombreHotel.contains("Hacienda San Jose", ignoreCase = true) -> {
                listOf(
                    R.drawable.ica_hacienda_san_jose_1,
                    R.drawable.ica_hacienda_san_jose_2,
                    R.drawable.ica_hacienda_san_jose_3
                )
            }
            nombreHotel.contains("Punta Sol", ignoreCase = true) -> {
                listOf(
                    R.drawable.tumbes_punta_sol_1,
                    R.drawable.tumbes_punta_sol_2,
                    R.drawable.tumbes_punta_sol_3
                )
            }
            nombreHotel.contains("Punta Sal", ignoreCase = true) -> {
                listOf(
                    R.drawable.tumbes_punta_sal_1,
                    R.drawable.tumbes_punta_sal_2,
                    R.drawable.tumbes_punta_sal_3
                )
            }
            nombreHotel.contains("Las Terrazas", ignoreCase = true) -> {
                listOf(
                    R.drawable.tumbes_las_terrazas_1,
                    R.drawable.tumbes_las_terrazas_2,
                    R.drawable.tumbes_las_terrazas_3
                )
            }
            nombreHotel.contains("Tierra Viva", ignoreCase = true) -> {
                listOf(
                    R.drawable.cusco_tierra_viva_1,
                    R.drawable.cusco_tierra_viva_2,
                    R.drawable.cusco_tierra_viva_3
                )
            }
            nombreHotel.contains("Hilton", ignoreCase = true) -> {
                listOf(
                    R.drawable.cusco_hilton_1,
                    R.drawable.cusco_hilton_2,
                    R.drawable.cusco_hilton_3
                )
            }
            else -> {
                listOf(
                    imagenBase,
                    R.drawable.lima_costa_del_sol_1, // Imagen por defecto
                    R.drawable.lima_costa_del_sol_2  // Otra imagen por defecto
                )
            }
        }
    }

    private fun obtenerDescripcionCompleta(nombreHotel: String): String {
        return when {
            nombreHotel.contains("Costa del Sol", ignoreCase = true) -> {
                "Un hermoso hotel con más de 36,000 metros cuadrados para diversos usos, cercados por extensos jardines, las pérgolas de la casona principal más allá de la balanza de elegancia y tradición, mientras que sus renovadas instalaciones ofrecen a los huéspedes todas las facilidades del mundo actual.\n\n" +
                        "Las habitaciones del hotel han sido pensadas y decoradas para recrear el señorío y la elegancia republicana. El hotel atraerá a visitantes tras su peculiar arquitectura y sus hermosos jardines.\n\n" +
                        "Nuestras instalaciones cuentan con restaurante de comida internacional, bar, piscina temperada, gimnasio, salas de conferencias y servicio de spa."
            }
            nombreHotel.contains("Miraflores Park", ignoreCase = true) -> {
                "Hotel de lujo ubicado en una ubicación privilegiada frente al Malecón de Miraflores, con espectaculares vistas al Océano Pacífico.\n\n" +
                        "Ofrece habitaciones elegantemente decoradas con todas las comodidades modernas, restaurante gourmet con chef premiado internacionalmente, spa de clase mundial y piscina infinity en la azotea.\n\n" +
                        "Perfecto para viajeros de negocios y turistas que buscan lo mejor de Lima."
            }
            nombreHotel.contains("JW Marriott", ignoreCase = true) -> {
                "Hotel cinco estrellas de la reconocida cadena Marriott, ubicado en una zona exclusiva de la ciudad.\n\n" +
                        "Combina arquitectura moderna con servicios de primera clase. Sus habitaciones amplias y luminosas ofrecen las mejores vistas de la ciudad.\n\n" +
                        "Cuenta con restaurante de comida fusión, centro de negocios, gimnasio equipado y salones para eventos corporativos y sociales."
            }
            nombreHotel.contains("Casa Andina", ignoreCase = true) -> {
                "Cadena hotelera peruana reconocida por su excelente servicio y atención personalizada.\n\n" +
                        "Las habitaciones están diseñadas pensando en la comodidad del huésped, con decoración que refleja la cultura local. El hotel ofrece desayuno buffet con productos regionales.\n\n" +
                        "Ubicación estratégica cerca de los principales atractivos turísticos y centros comerciales."
            }
            nombreHotel.contains("Belmond", ignoreCase = true) -> {
                "Ubicado en un antiguo monasterio del siglo XVI, este hotel de lujo es una joya arquitectónica que combina historia con elegancia contemporánea.\n\n" +
                        "Sus habitaciones están decoradas con antigüedades coloniales y obras de arte de la escuela cusqueña. El claustro central es un oasis de tranquilidad en el corazón de la ciudad.\n\n" +
                        "El restaurante ofrece una experiencia gastronómica única con ingredientes andinos de alta calidad."
            }
            else -> {
                "Hotel confortable que ofrece todas las comodidades necesarias para una estadía placentera.\n\n" +
                        "Las habitaciones están equipadas con aire acondicionado, TV cable, WiFi gratuito y baño privado. El personal está capacitado para atender todas sus necesidades.\n\n" +
                        "Incluye desayuno buffet, servicio de lavandería y asistencia turística las 24 horas."
            }
        }
    }

    private fun obtenerUbicacion(nombreHotel: String): String {
        return when {
            nombreHotel.contains("Arequipa", ignoreCase = true) -> "Plaza Bolívar s/n Urb. Selva Alegre, Arequipa - Perú"
            nombreHotel.contains("Lima", ignoreCase = true) -> "Av. José Larco 1301, Miraflores, Lima - Perú"
            nombreHotel.contains("Cusco", ignoreCase = true) -> "Plaza de Armas, Cusco - Perú"
            nombreHotel.contains("Ica", ignoreCase = true) -> "Av. La Angostura 355, Ica - Perú"
            nombreHotel.contains("Tumbes", ignoreCase = true) -> "Av. Tumbes 317, Tumbes - Perú"
            else -> "Centro de la ciudad"
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}