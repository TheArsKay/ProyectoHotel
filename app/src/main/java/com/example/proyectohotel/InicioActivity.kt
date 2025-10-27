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


class InicioActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView
    private lateinit var toolbar: Toolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inicio)

        // Inicializar vistas
        toolbar = findViewById(R.id.toolbar)
        drawerLayout = findViewById(R.id.drawer_layout)
        navigationView = findViewById(R.id.nav_view)

        // Configurar toolbar
        setSupportActionBar(toolbar)

        // Configurar el botón hamburguesa para abrir el drawer
        val toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Configurar el listener del NavigationView
        navigationView.setNavigationItemSelectedListener(this)

        // NUEVA FORMA: Manejar el botón atrás
        onBackPressedDispatcher.addCallback(this) {
            if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                drawerLayout.closeDrawer(GravityCompat.START)
            } else {
                finish()
            }
        }

        // Configurar clicks en las tarjetas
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

        // Botón Departamento
        findViewById<View>(R.id.btnDepartamento).setOnClickListener {
            Toast.makeText(this, "Filtrar por departamento", Toast.LENGTH_SHORT).show()
        }

        // Asegurarse de que el drawer esté cerrado al iniciar
        drawerLayout.closeDrawer(GravityCompat.START)
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        // Manejar clicks en el menú del drawer
        when (item.itemId) {
            R.id.nav_inicio -> {
                Toast.makeText(this, "Inicio", Toast.LENGTH_SHORT).show()
            }
            R.id.nav_perfil -> {
                Toast.makeText(this, "Mi Perfil", Toast.LENGTH_SHORT).show()
                // val intent = Intent(this, PerfilActivity::class.java)
                // startActivity(intent)
            }
            R.id.nav_reservas -> {
                Toast.makeText(this, "Mis Reservas", Toast.LENGTH_SHORT).show()
                // val intent = Intent(this, ReservasActivity::class.java)
                // startActivity(intent)
            }
            R.id.nav_ofertas -> {
                Toast.makeText(this, "Ofertas", Toast.LENGTH_SHORT).show()
                // val intent = Intent(this, OfertasActivity::class.java)
                // startActivity(intent)
            }
            R.id.nav_experiencias -> {
                Toast.makeText(this, "Experiencias", Toast.LENGTH_SHORT).show()
                // val intent = Intent(this, ExperienciasActivity::class.java)
                // startActivity(intent)
            }
        }

        // Cerrar el drawer después de hacer click
        drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }
}