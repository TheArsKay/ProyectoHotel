package com.example.proyectohotel

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import java.text.SimpleDateFormat
import java.util.*
import android.content.Intent

class ReservaActivity : AppCompatActivity() {

    private var numeroHuespedes = 1
    private var fechaLlegada: Calendar? = null
    private var fechaSalida: Calendar? = null
    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    private val serviciosSeleccionados = mutableListOf<String>()
    private var precioHabitacion = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reserva)

        // Configurar toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbarReserva)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Reservar Habitación"

        // Recibir datos del hotel
        val nombreHotel = intent.getStringExtra("NOMBRE_HOTEL") ?: "Hotel"
        val precio = intent.getStringExtra("PRECIO") ?: "S/. 0"

        // Extraer precio numérico
        precioHabitacion = precio.replace(Regex("[^0-9.]"), "").toDoubleOrNull() ?: 0.0

        findViewById<TextView>(R.id.tvNombreHotelReserva).text = nombreHotel

        // Configurar Spinner de tipo de habitación
        configurarSpinnerHabitacion()

        // Configurar botones de número de huéspedes
        configurarHuespedes()

        // Configurar selectores de fecha
        configurarFechas()

        // Configurar servicios adicionales
        configurarServicios()

        // Botón pagar
        findViewById<Button>(R.id.btnPagar).setOnClickListener {
            procesarPago()
        }
    }

    private fun configurarSpinnerHabitacion() {
        val spinner = findViewById<Spinner>(R.id.spinnerTipoHabitacion)
        val tiposHabitacion = arrayOf(
            "Habitación Simple - S/. $precioHabitacion",
            "Habitación Doble - S/. ${precioHabitacion * 1.5}",
            "Habitación Suite - S/. ${precioHabitacion * 2}",
            "Habitación Deluxe - S/. ${precioHabitacion * 2.5}"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, tiposHabitacion)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val tipo = when (position) {
                    0 -> "Simple"
                    1 -> "Doble"
                    2 -> "Suite"
                    else -> "Deluxe"
                }
                findViewById<TextView>(R.id.tvResumenHabitacion).text = tipo
                actualizarPrecioTotal()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun configurarHuespedes() {
        val tvNumero = findViewById<TextView>(R.id.tvNumeroHuespedes)
        val btnMenos = findViewById<Button>(R.id.btnMenosHuespedes)
        val btnMas = findViewById<Button>(R.id.btnMasHuespedes)

        btnMenos.setOnClickListener {
            if (numeroHuespedes > 1) {
                numeroHuespedes--
                tvNumero.text = numeroHuespedes.toString()
                findViewById<TextView>(R.id.tvResumenHuespedes).text = numeroHuespedes.toString()
            }
        }

        btnMas.setOnClickListener {
            if (numeroHuespedes < 10) {
                numeroHuespedes++
                tvNumero.text = numeroHuespedes.toString()
                findViewById<TextView>(R.id.tvResumenHuespedes).text = numeroHuespedes.toString()
            }
        }
    }

    private fun configurarFechas() {
        val btnLlegada = findViewById<Button>(R.id.btnFechaLlegada)
        val btnSalida = findViewById<Button>(R.id.btnFechaSalida)

        btnLlegada.setOnClickListener {
            mostrarDatePicker { fecha ->
                fechaLlegada = fecha
                btnLlegada.text = dateFormat.format(fecha.time)
                actualizarResumenFechas()
            }
        }

        btnSalida.setOnClickListener {
            if (fechaLlegada == null) {
                Toast.makeText(this, "Primero seleccione fecha de llegada", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            mostrarDatePicker { fecha ->
                if (fecha.timeInMillis > fechaLlegada!!.timeInMillis) {
                    fechaSalida = fecha
                    btnSalida.text = dateFormat.format(fecha.time)
                    actualizarResumenFechas()
                    actualizarPrecioTotal()
                } else {
                    Toast.makeText(this, "La fecha de salida debe ser posterior a la llegada", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun mostrarDatePicker(onDateSelected: (Calendar) -> Unit) {
        val calendar = Calendar.getInstance()
        val datePickerDialog = DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                val selectedDate = Calendar.getInstance()
                selectedDate.set(year, month, dayOfMonth)
                onDateSelected(selectedDate)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
        datePickerDialog.datePicker.minDate = calendar.timeInMillis
        datePickerDialog.show()
    }

    private fun configurarServicios() {
        val btnExpandir = findViewById<Button>(R.id.btnExpandirServicios)
        val layoutFormulario = findViewById<LinearLayout>(R.id.layoutFormularioServicios)
        val tvServiciosAgregados = findViewById<TextView>(R.id.tvServiciosAgregados)

        // Configurar spinners del formulario
        configurarSpinnersServicios()

        // Toggle para mostrar/ocultar el formulario
        var formularioVisible = false
        btnExpandir.setOnClickListener {
            formularioVisible = !formularioVisible
            if (formularioVisible) {
                layoutFormulario.visibility = View.VISIBLE
                btnExpandir.text = "▲ Ocultar Formulario"
            } else {
                layoutFormulario.visibility = View.GONE
                btnExpandir.text = "▼ Agregar Servicio de Espacio"
            }
        }

        // Botón para confirmar y agregar el servicio
        findViewById<Button>(R.id.btnConfirmarServicio).setOnClickListener {
            val tipoReserva = findViewById<Spinner>(R.id.spinnerTipoReserva).selectedItem.toString()
            val fecha = findViewById<EditText>(R.id.etDiaServicio).text.toString()
            val hora = findViewById<Spinner>(R.id.spinnerHoraServicio).selectedItem.toString()
            val periodo = findViewById<Spinner>(R.id.spinnerPeriodoServicio).selectedItem.toString()
            val tiempo = findViewById<EditText>(R.id.etTiempoDetalles).text.toString()
            val nombreUsuario = findViewById<EditText>(R.id.etNombreUsuarioServicio).text.toString()

            // Validar campos
            if (fecha.isEmpty() || nombreUsuario.isEmpty()) {
                Toast.makeText(this, "Complete todos los campos obligatorios", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Crear descripción del servicio
            val servicioDescripcion = "$tipoReserva\nFecha: $fecha $hora $periodo\nTiempo: $tiempo\nUsuario: $nombreUsuario"
            serviciosSeleccionados.add(servicioDescripcion)

            // Mostrar servicios agregados
            tvServiciosAgregados.visibility = View.VISIBLE
            tvServiciosAgregados.text = "Servicios agregados:\n\n" + serviciosSeleccionados.joinToString("\n\n---\n\n")

            // Limpiar formulario
            findViewById<EditText>(R.id.etDiaServicio).setText("")
            findViewById<EditText>(R.id.etTiempoDetalles).setText("")
            findViewById<EditText>(R.id.etNombreUsuarioServicio).setText("")

            // Ocultar formulario
            layoutFormulario.visibility = View.GONE
            btnExpandir.text = "▼ Agregar Servicio de Espacio"
            formularioVisible = false

            Toast.makeText(this, "Servicio agregado correctamente", Toast.LENGTH_SHORT).show()
        }
    }

    private fun configurarSpinnersServicios() {
        // Spinner Tipo de Reserva
        val spinnerTipoReserva = findViewById<Spinner>(R.id.spinnerTipoReserva)
        val tiposReserva = arrayOf(
            "Seleccione",
            "Sala de Conferencias",
            "Salón de Eventos",
            "Área de Spa",
            "Cancha Deportiva",
            "Piscina Privada"
        )
        spinnerTipoReserva.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, tiposReserva).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        // Spinner Hora
        val spinnerHora = findViewById<Spinner>(R.id.spinnerHoraServicio)
        val horas = Array(24) { String.format("%02d", it) }
        spinnerHora.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, horas).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        // Spinner Periodo (am/pm)
        val spinnerPeriodo = findViewById<Spinner>(R.id.spinnerPeriodoServicio)
        val periodos = arrayOf("am", "pm")
        spinnerPeriodo.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, periodos).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
    }

    private fun actualizarResumenFechas() {
        if (fechaLlegada != null && fechaSalida != null) {
            val fechas = "${dateFormat.format(fechaLlegada!!.time)} a ${dateFormat.format(fechaSalida!!.time)}"
            findViewById<TextView>(R.id.tvResumenFechas).text = fechas
        }
    }

    private fun actualizarPrecioTotal() {
        var total = 0.0

        // Precio base de habitación
        val spinner = findViewById<Spinner>(R.id.spinnerTipoHabitacion)
        total += when (spinner.selectedItemPosition) {
            0 -> precioHabitacion
            1 -> precioHabitacion * 1.5
            2 -> precioHabitacion * 2
            else -> precioHabitacion * 2.5
        }

        // Multiplicar por número de noches
        if (fechaLlegada != null && fechaSalida != null) {
            val dias = ((fechaSalida!!.timeInMillis - fechaLlegada!!.timeInMillis) / (1000 * 60 * 60 * 24)).toInt()
            total *= dias.coerceAtLeast(1)
        }

        // Sumar servicios adicionales
        serviciosSeleccionados.forEach { servicio ->
            val precio = servicio.substringAfter("S/. ").toDoubleOrNull() ?: 0.0
            total += precio
        }

        findViewById<TextView>(R.id.tvPrecioTotal).text = "S/. %.2f".format(total)
    }

    private fun procesarPago() {
        // Validaciones
        if (fechaLlegada == null || fechaSalida == null) {
            Toast.makeText(this, "Por favor seleccione las fechas de estadía", Toast.LENGTH_SHORT).show()
            return
        }

        // Obtener datos para enviar
        val nombreHotel = intent.getStringExtra("NOMBRE_HOTEL") ?: "Hotel"
        val spinner = findViewById<Spinner>(R.id.spinnerTipoHabitacion)
        val tipoHabitacion = when (spinner.selectedItemPosition) {
            0 -> "Habitación Simple"
            1 -> "Habitación Doble"
            2 -> "Habitación Suite"
            else -> "Habitación Deluxe"
        }

        val duracion = ((fechaSalida!!.timeInMillis - fechaLlegada!!.timeInMillis) / (1000 * 60 * 60 * 24)).toInt()
        val montoTotal = findViewById<TextView>(R.id.tvPrecioTotal).text.toString()

        // Formatear servicios de espacios
        val serviciosEspaciosTexto = if (serviciosSeleccionados.isEmpty()) {
            ""
        } else {
            serviciosSeleccionados.joinToString("\n\n")
        }

        // Abrir activity de pago
        val intent = Intent(this, PagoActivity::class.java)
        intent.putExtra("NOMBRE_HOTEL", nombreHotel)
        intent.putExtra("TIPO_HABITACION", tipoHabitacion)
        intent.putExtra("NUMERO_HUESPEDES", numeroHuespedes)
        intent.putExtra("FECHA_LLEGADA", dateFormat.format(fechaLlegada!!.time))
        intent.putExtra("FECHA_SALIDA", dateFormat.format(fechaSalida!!.time))
        intent.putExtra("DURACION", duracion)
        intent.putExtra("MONTO_TOTAL", montoTotal)
        intent.putExtra("SERVICIOS_ESPACIOS", serviciosEspaciosTexto)
        startActivity(intent)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}