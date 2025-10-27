package com.example.proyectohotel

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import java.util.*

class ConfirmacionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmacion)

        // Configurar toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbarConfirmacion)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Confirmación"

        // Recibir datos de la reserva
        val nombreHotel = intent.getStringExtra("NOMBRE_HOTEL") ?: "Hotel"
        val montoTotal = intent.getStringExtra("MONTO_TOTAL") ?: "S/. 0.00"

        // Generar código de reserva único
        val codigoReserva = generarCodigoReserva()

        // Mostrar detalles
        val tvDetalles = findViewById<TextView>(R.id.tvDetallesConfirmacion)
        tvDetalles.text = "Hotel: $nombreHotel\nCódigo de reserva: $codigoReserva\nMonto pagado: $montoTotal"

        // Botón volver al inicio
        findViewById<Button>(R.id.btnVolverInicio).setOnClickListener {
            volverAlInicio()
        }
    }

    private fun generarCodigoReserva(): String {
        val random = Random()
        val numero = random.nextInt(999999) + 1
        return "#HST-${Calendar.getInstance().get(Calendar.YEAR)}-${String.format("%06d", numero)}"
    }

    private fun volverAlInicio() {
        // Crear intent para ir a InicioActivity
        val intent = Intent(this, InicioActivity::class.java)
        // Limpiar todo el stack de activities anteriores
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }
}