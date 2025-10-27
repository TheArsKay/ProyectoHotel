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

        // Lista de imágenes (3 imágenes del hotel)
        val imagenes = listOf(imagenResId, imagenResId, imagenResId) // Por ahora usa la misma imagen 3 veces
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

    // ✏️ AQUÍ PUEDES EDITAR LAS DESCRIPCIONES COMPLETAS DE CADA HOTEL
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