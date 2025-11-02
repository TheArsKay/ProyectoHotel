package com.example.proyectohotel

import android.content.Intent
import android.os.Bundle
import android.util.Patterns // Para validar email
import android.widget.Button
import android.widget.EditText
// import android.widget.RadioGroup // Importa si le das un ID a tu RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
// Importaciones de Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class RegistrarteActivity : AppCompatActivity() {


    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registrarte) // Vincula con el XML


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        auth = Firebase.auth

        // --- Obtener referencias usando los IDs EXACTOS del XML ---
        val etNombre = findViewById<EditText>(R.id.etNombreR)
        val etApellido = findViewById<EditText>(R.id.etApelllidoR) // ID con triple 'l'
        // val rgGenero = findViewById<RadioGroup>(R.id.tu_id_para_radiogroup) // Tu RadioGroup no tiene ID en el XML
        val etCorreo = findViewById<EditText>(R.id.etCorreoR)
        val etContra = findViewById<EditText>(R.id.etNewContraR)
        // El botón "Registrarte" tiene el ID "btnInicioSesion" en tu XML
        val btnRegistrar = findViewById<Button>(R.id.btnInicioSesion)
        val tvCuentaExistente = findViewById<TextView>(R.id.tvCuentaExistente)


        btnRegistrar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val apellido = etApellido.text.toString().trim()
            val correo = etCorreo.text.toString().trim()
            val contra = etContra.text.toString().trim()


            if (nombre.isEmpty() || apellido.isEmpty() || correo.isEmpty() || contra.isEmpty()) {
                Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                Toast.makeText(this, "Ingresa un correo electrónico válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (contra.length < 6) {
                Toast.makeText(this, "La contraseña debe tener al menos 6 caracteres", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            auth.createUserWithEmailAndPassword(correo, contra)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(this, "Registro exitoso.", Toast.LENGTH_SHORT).show()

                        val intent = Intent(this, Registroexitoso::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        startActivity(intent)
                        finish() // Cierra esta actividad

                    } else {
                        Toast.makeText(baseContext, "Falló el registro: ${task.exception?.message}",
                            Toast.LENGTH_LONG).show()
                    }
                }
        }

        tvCuentaExistente.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}