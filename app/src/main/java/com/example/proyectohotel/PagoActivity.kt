package com.example.proyectohotel

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.google.android.material.card.MaterialCardView
import android.content.Intent

class PagoActivity : AppCompatActivity() {

    private var metodoSeleccionado = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pago)

        // Configurar toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbarPago)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Confirmar Pago"

        // Recibir datos de la reserva
        val nombreHotel = intent.getStringExtra("NOMBRE_HOTEL") ?: "Hotel"
        val tipoHabitacion = intent.getStringExtra("TIPO_HABITACION") ?: "Simple"
        val numeroHuespedes = intent.getIntExtra("NUMERO_HUESPEDES", 1)
        val fechaLlegada = intent.getStringExtra("FECHA_LLEGADA") ?: ""
        val fechaSalida = intent.getStringExtra("FECHA_SALIDA") ?: ""
        val duracion = intent.getIntExtra("DURACION", 1)
        val montoTotal = intent.getStringExtra("MONTO_TOTAL") ?: "S/. 0.00"
        val serviciosEspacios = intent.getStringExtra("SERVICIOS_ESPACIOS") ?: ""

        // Configurar resumen
        findViewById<TextView>(R.id.tvNombreHotelPago).text = nombreHotel
        findViewById<TextView>(R.id.tvResumenTipoHabitacion).text = "Tipo de Habitación: $tipoHabitacion"
        findViewById<TextView>(R.id.tvResumenNumeroHuespedes).text = "N° de Huéspedes: $numeroHuespedes ${if (numeroHuespedes == 1) "adulto" else "adultos"}"
        findViewById<TextView>(R.id.tvResumenFechaLlegada).text = "Llegada: $fechaLlegada"
        findViewById<TextView>(R.id.tvResumenFechaSalida).text = "Salida: $fechaSalida"
        findViewById<TextView>(R.id.tvResumenDuracion).text = "Duración: $duracion ${if (duracion == 1) "noche" else "noches"}"
        findViewById<TextView>(R.id.tvMontoTotal).text = montoTotal

        // Mostrar servicios de espacios si existen
        if (serviciosEspacios.isNotEmpty()) {
            findViewById<TextView>(R.id.tvTituloServiciosAgregados).visibility = TextView.VISIBLE
            findViewById<TextView>(R.id.tvResumenServiciosEspacios).apply {
                visibility = TextView.VISIBLE
                text = serviciosEspacios
            }
        }

        // Configurar métodos de pago
        configurarMetodosPago()

        // Botón confirmar pago
        findViewById<Button>(R.id.btnConfirmarPago).setOnClickListener {
            procesarPago()
        }
    }

    private fun configurarMetodosPago() {
        val tvMetodo = findViewById<TextView>(R.id.tvMetodoSeleccionado)

        // Lista de todas las tarjetas
        val metodosCards = listOf(
            Pair(findViewById<MaterialCardView>(R.id.cardVisa), "VISA"),
            Pair(findViewById<MaterialCardView>(R.id.cardMastercard), "Mastercard"),
            Pair(findViewById<MaterialCardView>(R.id.cardDiners), "Diners Club"),
            Pair(findViewById<MaterialCardView>(R.id.cardDiscover), "Discover"),
            Pair(findViewById<MaterialCardView>(R.id.cardYape), "YAPE"),
            Pair(findViewById<MaterialCardView>(R.id.cardGPay), "Google Pay"),
            Pair(findViewById<MaterialCardView>(R.id.cardElo), "ELO"),
            Pair(findViewById<MaterialCardView>(R.id.cardAmex), "American Express")
        )

        // Configurar click para cada método
        metodosCards.forEach { (card, metodo) ->
            card.setOnClickListener {
                metodoSeleccionado = metodo
                tvMetodo.text = "Método seleccionado: $metodo"

                // Resetear todas las tarjetas
                metodosCards.forEach { (c, _) ->
                    c.strokeWidth = 0
                    c.strokeColor = 0
                }

                // Marcar la seleccionada
                card.strokeWidth = 6
                card.strokeColor = getColor(R.color.purple_primary)

                Toast.makeText(this, "Método $metodo seleccionado", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun procesarPago() {
        // Validar que se haya seleccionado un método
        if (metodoSeleccionado.isEmpty()) {
            Toast.makeText(this, "Por favor seleccione un método de pago", Toast.LENGTH_SHORT).show()
            return
        }

        // Mostrar diálogo de confirmación
        val monto = findViewById<TextView>(R.id.tvMontoTotal).text
        AlertDialog.Builder(this)
            .setTitle("Confirmar Pago")
            .setMessage("¿Confirma el pago de $monto con $metodoSeleccionado?")
            .setPositiveButton("Confirmar") { _, _ ->
                // Aquí iría la integración con la pasarela de pago
                mostrarExitoReserva()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun mostrarExitoReserva() {
        // Obtener datos para enviar a la confirmación
        val nombreHotel = intent.getStringExtra("NOMBRE_HOTEL") ?: "Hotel"
        val montoTotal = intent.getStringExtra("MONTO_TOTAL") ?: "S/. 0.00"

        // Ir a la pantalla de confirmación
        val intent = Intent(this, ConfirmacionActivity::class.java)
        intent.putExtra("NOMBRE_HOTEL", nombreHotel)
        intent.putExtra("MONTO_TOTAL", montoTotal)
        // Limpiar el stack de actividades anteriores
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}