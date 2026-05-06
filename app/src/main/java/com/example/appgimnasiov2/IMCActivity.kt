package com.example.appgimnasiov2

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import java.text.SimpleDateFormat
import java.util.*

class IMCActivity : AppCompatActivity() {

    private lateinit var etEdad: EditText
    private lateinit var spinnerGenero: Spinner
    private lateinit var etAltura: EditText
    private lateinit var etPeso: EditText
    private lateinit var btnCalcular: MaterialButton
    private lateinit var cardResultados: View
    private lateinit var tvIMCValor: TextView
    private lateinit var tvClasificacion: TextView
    private lateinit var tvRangoSaludable: TextView
    private lateinit var tvRecomendacion: TextView
    private lateinit var btnGuardarIMC: MaterialButton
    private lateinit var bottomNav: BottomNavigationView

    private lateinit var sharedPrefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_imc)

        // Inicializar SharedPreferences
        sharedPrefs = getSharedPreferences("imc_registros", Context.MODE_PRIVATE)

        // Inicializar vistas
        initViews()

        // Configurar spinner de género
        setupGenderSpinner()

        // Configurar botón calcular
        btnCalcular.setOnClickListener {
            calcularIMC()
        }

        // Botón guardar registro
        btnGuardarIMC.setOnClickListener {
            guardarRegistroActual()
        }

        // Configurar bottom navigation
        setupBottomNav()
    }

    private fun initViews() {
        etEdad = findViewById(R.id.etEdad)
        spinnerGenero = findViewById(R.id.spinnerGenero)
        etAltura = findViewById(R.id.etAltura)
        etPeso = findViewById(R.id.etPeso)
        btnCalcular = findViewById(R.id.btnCalcular)
        cardResultados = findViewById(R.id.cardResultados)
        tvIMCValor = findViewById(R.id.tvIMCValor)
        tvClasificacion = findViewById(R.id.tvClasificacion)
        tvRangoSaludable = findViewById(R.id.tvRangoSaludable)
        tvRecomendacion = findViewById(R.id.tvRecomendacion)
        btnGuardarIMC = findViewById(R.id.btnGuardarIMC)
        bottomNav = findViewById(R.id.bottomNav)

        // Cargar último registro si existe
        cargarUltimoRegistro()
    }

    private fun setupGenderSpinner() {
        val generos = listOf("Seleccionar", "Masculino", "Femenino", "Otro")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, generos)
        spinnerGenero.adapter = adapter
    }

    private fun calcularIMC() {
        // Validar campos
        val edadStr = etEdad.text.toString()
        val alturaStr = etAltura.text.toString()
        val pesoStr = etPeso.text.toString()
        val genero = spinnerGenero.selectedItem.toString()

        if (edadStr.isEmpty()) {
            etEdad.error = "Ingresa tu edad"
            return
        }

        if (alturaStr.isEmpty()) {
            etAltura.error = "Ingresa tu altura"
            return
        }

        if (pesoStr.isEmpty()) {
            etPeso.error = "Ingresa tu peso"
            return
        }

        if (genero == "Seleccionar") {
            Toast.makeText(this, "Selecciona tu género", Toast.LENGTH_SHORT).show()
            return
        }

        val edad = edadStr.toInt()
        val altura = alturaStr.toFloat() / 100 // Convertir a metros
        val peso = pesoStr.toFloat()

        if (altura <= 0 || peso <= 0) {
            Toast.makeText(this, "Valores inválidos", Toast.LENGTH_SHORT).show()
            return
        }

        // Calcular IMC
        val imc = peso / (altura * altura)
        val imcRedondeado = String.format("%.1f", imc)

        // Determinar clasificación
        val (clasificacion, color, rangoSaludable) = when {
            imc < 18.5 -> Triple("Bajo peso", "#FFA726", "Recomendado: 18.5 - 24.9")
            imc < 25 -> Triple("Peso normal", "#4CAF50", "Recomendado: 18.5 - 24.9")
            imc < 30 -> Triple("Sobrepeso", "#FF9800", "Recomendado: 18.5 - 24.9")
            else -> Triple("Obesidad", "#F44336", "Recomendado: 18.5 - 24.9")
        }

        // Determinar recomendación
        val recomendacion = when {
            imc < 18.5 -> generarRecomendacionBajoPeso()
            imc < 25 -> generarRecomendacionNormal()
            imc < 30 -> generarRecomendacionSobrepeso()
            else -> generarRecomendacionObesidad()
        }

        // Mostrar resultados
        tvIMCValor.text = imcRedondeado
        tvClasificacion.text = clasificacion
        tvRangoSaludable.text = rangoSaludable
        tvRecomendacion.text = recomendacion
        btnGuardarIMC.visibility = View.VISIBLE
        cardResultados.visibility = View.VISIBLE

        // Cambiar color según clasificación
        val colorInt = android.graphics.Color.parseColor(color)
        tvClasificacion.setTextColor(colorInt)

        // Scroll hacia resultados
        cardResultados.requestFocusFromTouch()
    }

    private fun generarRecomendacionBajoPeso(): String {
        return "⚡ Tienes bajo peso. Es importante que aumentes tu masa corporal de forma saludable.\n\n" +
                "• Aumenta tu ingesta calórica con alimentos nutritivos\n" +
                "• Incluye proteínas magras (pollo, pescado, huevos, legumbres)\n" +
                "• Agrega carbohidratos complejos (arroz integral, avena, quinoa)\n" +
                "• Realiza entrenamiento de fuerza para ganar músculo\n" +
                "• Consulta a un nutricionista para un plan personalizado"
    }

    private fun generarRecomendacionNormal(): String {
        return "✅ ¡Felicidades! Tu peso es saludable.\n\n" +
                "• Mantén una alimentación balanceada\n" +
                "• Haz ejercicio regularmente (3-5 veces por semana)\n" +
                "• Combina cardio y entrenamiento de fuerza\n" +
                "• Duerme 7-8 horas diarias\n" +
                "• Sigue así para mantener tu salud óptima"
    }

    private fun generarRecomendacionSobrepeso(): String {
        return "⚠️ Tienes sobrepeso. Pequeños cambios pueden marcar la diferencia.\n\n" +
                "• Reduce el consumo de azúcares y grasas saturadas\n" +
                "• Aumenta tu consumo de frutas, verduras y fibra\n" +
                "• Haz ejercicio aeróbico 30-45 minutos diarios\n" +
                "• Bebe 2-3 litros de agua al día\n" +
                "• Establece metas realistas: perder 0.5-1kg por semana"
    }

    private fun generarRecomendacionObesidad(): String {
        return "❗ Tu salud es prioridad. Te recomendamos:\n\n" +
                "• Consultar con un médico o nutricionista\n" +
                "• Iniciar con actividad física moderada (caminar 30 min/día)\n" +
                "• Eliminar bebidas azucaradas y comida procesada\n" +
                "• Comer porciones más pequeñas y frecuentes\n" +
                "• Buscar apoyo profesional para un plan sostenible\n" +
                "• ¡Cada pequeño paso cuenta hacia una vida más saludable!"
    }

    private fun guardarRegistroActual() {
        val fecha = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale("es")).format(Date())
        val edad = etEdad.text.toString()
        val genero = spinnerGenero.selectedItem.toString()
        val altura = etAltura.text.toString()
        val peso = etPeso.text.toString()
        val imc = tvIMCValor.text.toString()
        val clasificacion = tvClasificacion.text.toString()

        val editor = sharedPrefs.edit()
        editor.putString("ultimo_imc", imc)
        editor.putString("ultimo_peso", peso)
        editor.putString("ultima_fecha", fecha)
        editor.putString("ultima_clasificacion", clasificacion)
        editor.putInt("ultima_edad", edad.toInt())
        editor.putString("ultimo_genero", genero)
        editor.putFloat("ultima_altura", altura.toFloat())
        editor.apply()

        Toast.makeText(this, "✅ Registro guardado: IMC $imc - $clasificacion", Toast.LENGTH_LONG).show()
    }

    private fun cargarUltimoRegistro() {
        val ultimoImc = sharedPrefs.getString("ultimo_imc", null)
        if (ultimoImc != null) {
            // Cargar datos guardados
            etEdad.setText(sharedPrefs.getInt("ultima_edad", 0).toString())
            etAltura.setText(sharedPrefs.getFloat("ultima_altura", 0f).toString())
            etPeso.setText(sharedPrefs.getString("ultimo_peso", ""))

            val genero = sharedPrefs.getString("ultimo_genero", "")
            if (genero != null && genero != "Seleccionar") {
                val position = when(genero) {
                    "Masculino" -> 1
                    "Femenino" -> 2
                    "Otro" -> 3
                    else -> 0
                }
                spinnerGenero.setSelection(position)
            }
        }
    }

    private fun setupBottomNav() {
        bottomNav.selectedItemId = R.id.nav_profile

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_calendar -> {
                    startActivity(Intent(this, CalendarioActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_profile -> {
                    true
                }
                else -> false
            }
        }
    }

    // Clase helper para retornar múltiples valores
    private data class Triple(val first: String, val second: String, val third: String)
}