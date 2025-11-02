package com.example.proyectohotel

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button

class Registroexitoso : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registroexitoso)

        // 1. Obtener una referencia al botón con ID 'btnGoLogin'
        val btnGoLogin: Button = findViewById(R.id.btnGoLogin)

        // 2. Establecer el listener de clic
        btnGoLogin.setOnClickListener {
            // 3. Crear el Intent para ir a la actividad de Login
            val intent = Intent(this, LoginActivity::class.java)

            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)

            // 4. Iniciar la actividad de Login
            startActivity(intent)

            // 5. Finalizar la actividad actual (Registroexitoso)
            finish()
        }

        // Configuración de los insets de la ventana (EdgeToEdge)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
