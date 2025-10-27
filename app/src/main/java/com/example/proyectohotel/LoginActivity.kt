package com.example.proyectohotel

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Declarar variable
        val etCorreo : EditText = findViewById<EditText>(R.id.etCorreo)
        val etContra : EditText = findViewById<EditText>(R.id.etContra)
        val tvRecuperar : TextView = findViewById<TextView>(R.id.tvRecuperar)
        val btnInicioSesion : Button = findViewById<Button>(R.id.btnInicioSesion)
        val tvRegistrate : TextView = findViewById<TextView>(R.id.tvRegistrate)

        //Botones
        btnInicioSesion.setOnClickListener {
            val correo = etCorreo.text.toString()
            val contra = etContra.text.toString()

            //Falta dar inicio a la pantalla correspondiente
        }
        tvRegistrate.setOnClickListener {
            val r : Intent = Intent(this, RegistrarteActivity::class.java)
            startActivity(r)
        }

        tvRecuperar.setOnClickListener {
            //falta recuperar
        }


    }
}