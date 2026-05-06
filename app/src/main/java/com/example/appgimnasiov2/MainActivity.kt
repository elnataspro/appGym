package com.example.appgimnasiov2

import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView
import java.util.Locale

// 🔥 IMPORTS
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: RutinaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔥 IDIOMA
        val locale = Locale("es")
        Locale.setDefault(locale)

        val config = Configuration()
        config.setLocale(locale)
        resources.updateConfiguration(config, resources.displayMetrics)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // 🔥 AJUSTE DE BORDES
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 🔥 🔥 🔥 ESTA LÍNEA ES LA CLAVE
        RutinasManager.cargar(this)

        // 🔥 RECYCLER
        val recycler = findViewById<RecyclerView>(R.id.recyclerRutinas)
        recycler.layoutManager = LinearLayoutManager(this)

        adapter = RutinaAdapter(RutinasManager.lista)
        recycler.adapter = adapter

        // 🔥 BOTÓN NUEVA RUTINA
        val btnNueva = findViewById<MaterialButton>(R.id.btnNuevaRutina)

        btnNueva.setOnClickListener {
            startActivity(Intent(this, CrearRutinaActivity::class.java))
        }

        // 🔥 BARRA INFERIOR
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        bottomNav.selectedItemId = R.id.nav_home

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_calendar -> {
                    startActivity(Intent(this, CalendarioActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, IMCActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }

    // 🔥 REFRESCAR AL REGRESAR
    override fun onResume() {
        super.onResume()
        adapter.notifyDataSetChanged()
    }
}