package com.example.proyectohotel

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.activity.addCallback
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView
// --- IMPORTACIONES AÑADIDAS ---
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase


class InicioActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView
    private lateinit var toolbar: Toolbar

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inicio)

        auth = Firebase.auth

        toolbar = findViewById(R.id.toolbar)
        drawerLayout = findViewById(R.id.drawer_layout)
        navigationView = findViewById(R.id.nav_view)

        setSupportActionBar(toolbar)

        val toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        navigationView.setNavigationItemSelectedListener(this)


        onBackPressedDispatcher.addCallback(this) {
            if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                drawerLayout.closeDrawer(GravityCompat.START)
            } else {

                finish()
            }
        }

        findViewById<View>(R.id.cardLima).setOnClickListener {
            val intent = Intent(this, HotelesActivity::class.java)
            intent.putExtra("CIUDAD", "Lima")
            startActivity(intent)
        }
        findViewById<View>(R.id.cardArequipa).setOnClickListener {
            val intent = Intent(this, HotelesActivity::class.java)
            intent.putExtra("CIUDAD", "Arequipa")
            startActivity(intent)
        }
        findViewById<View>(R.id.cardIca).setOnClickListener {
            val intent = Intent(this, HotelesActivity::class.java)
            intent.putExtra("CIUDAD", "Ica")
            startActivity(intent)
        }
        findViewById<View>(R.id.cardTumbes).setOnClickListener {
            val intent = Intent(this, HotelesActivity::class.java)
            intent.putExtra("CIUDAD", "Tumbes")
            startActivity(intent)
        }
        findViewById<View>(R.id.cardCusco).setOnClickListener {
            val intent = Intent(this, HotelesActivity::class.java)
            intent.putExtra("CIUDAD", "Cusco")
            startActivity(intent)
        }
        findViewById<View>(R.id.btnDepartamento).setOnClickListener {
            Toast.makeText(this, "Filtrar por departamento", Toast.LENGTH_SHORT).show()
        }

        drawerLayout.closeDrawer(GravityCompat.START)
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        // Manejar clicks en el menú del drawer
        when (item.itemId) {
            R.id.nav_inicio -> {
                Toast.makeText(this, "Inicio", Toast.LENGTH_SHORT).show()
                // Ya estamos en Inicio, no hacemos nada más
            }
            R.id.nav_perfil -> {
                Toast.makeText(this, "Mi Perfil (No implementado)", Toast.LENGTH_SHORT).show()
                // val intent = Intent(this, PerfilActivity::class.java)
                // startActivity(intent)
            }
            R.id.nav_reservas -> {
                Toast.makeText(this, "Mis Reservas (No implementado)", Toast.LENGTH_SHORT).show()
                // val intent = Intent(this, ReservasActivity::class.java)
                // startActivity(intent)
            }
            R.id.nav_cerrar_sesion -> {
                auth.signOut()
                Toast.makeText(this, "Sesión cerrada.", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, LoginActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)

                finish()
            }
        }

        drawerLayout.closeDrawer(GravityCompat.START)
        return true // Indica que el evento fue manejado
    }

}