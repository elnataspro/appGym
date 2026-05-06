package com.example.appgimnasiov2

import android.graphics.Color
import android.os.Bundle
import android.widget.CalendarView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*
import android.content.Intent
import com.google.android.material.bottomnavigation.BottomNavigationView

class CalendarioActivity : AppCompatActivity() {

    private val estados = mutableMapOf<String, Int>()
    private var ultimaFechaSeleccionada: String? = null

    // 0 = seleccionado
    // 1 = completado
    // 2 = no completado

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calendario)

        val calendarView = findViewById<CalendarView>(R.id.calendarView)
        val tvMes = findViewById<TextView>(R.id.tvMes)
        val textView = findViewById<TextView>(R.id.textView3)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        // 🔥 MES INICIAL
        actualizarMes(calendarView.date, tvMes)

        // 🔥 BARRA INFERIOR
        bottomNav.selectedItemId = R.id.nav_calendar

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                    true
                }

                R.id.nav_calendar -> {
                    true
                }

                R.id.nav_profile -> {
                    // futura pantalla
                    true
                }

                else -> false
            }
        }

        // 🔥 CLICK EN DÍA
        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->

            val fecha = "$dayOfMonth/${month + 1}/$year"

            // 🔥 ACTUALIZA MES AL TOCAR
            val cal = Calendar.getInstance()
            cal.set(year, month, dayOfMonth)
            actualizarMes(cal.timeInMillis, tvMes)

            val estadoActual = estados[fecha] ?: -1

            val nuevoEstado = if (fecha != ultimaFechaSeleccionada) {
                0
            } else {
                when (estadoActual) {
                    0 -> 1
                    1 -> 2
                    else -> -1
                }
            }

            ultimaFechaSeleccionada = fecha

            if (nuevoEstado == -1) {
                estados.remove(fecha)
                textView.text = "Sin estado: $fecha"
                textView.setTextColor(Color.WHITE)
            } else {
                estados[fecha] = nuevoEstado

                when (nuevoEstado) {
                    0 -> {
                        textView.text = "📅 Día seleccionado: $fecha"
                        textView.setTextColor(Color.WHITE)
                    }
                    1 -> {
                        textView.text = "✔ Día completado: $fecha"
                        textView.setTextColor(Color.GREEN)
                    }
                    2 -> {
                        textView.text = "❌ Día no completado: $fecha"
                        textView.setTextColor(Color.RED)
                    }
                }
            }
        }
    }

    // 📅 FUNCIÓN PARA MOSTRAR MES
    private fun actualizarMes(timeInMillis: Long, tvMes: TextView) {
        val formato = SimpleDateFormat("MMMM yyyy", Locale("es"))
        val texto = formato.format(Date(timeInMillis))

        tvMes.text = texto.replaceFirstChar {
            if (it.isLowerCase()) it.titlecase(Locale("es")) else it.toString()
        }
    }
}