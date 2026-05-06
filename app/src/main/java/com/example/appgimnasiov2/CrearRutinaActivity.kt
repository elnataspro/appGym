package com.example.appgimnasiov2

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CrearRutinaActivity : AppCompatActivity() {

    private var modoEdicion = false
    private var posicion = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_crear_rutina)

        val spinnerDia = findViewById<Spinner>(R.id.spinnerDia)
        val spinnerGrupo = findViewById<Spinner>(R.id.spinnerGrupo)
        val etEjercicios = findViewById<EditText>(R.id.etEjercicios)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)

        val dias = listOf("Lunes","Martes","Miércoles","Jueves","Viernes","Sábado","Domingo")
        val grupos = listOf("Pecho","Espalda","Pierna","Bíceps","Tríceps","Hombro","Full Body")

        spinnerDia.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, dias)
        spinnerGrupo.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, grupos)

        // 🔥 DETECTAR SI ES EDICIÓN
        modoEdicion = intent.getBooleanExtra("editar", false)

        if (modoEdicion) {
            posicion = intent.getIntExtra("posicion", -1)

            val dia = intent.getStringExtra("dia")
            val grupo = intent.getStringExtra("grupo")
            val ejercicios = intent.getStringExtra("ejercicios")

            spinnerDia.setSelection(dias.indexOf(dia))
            spinnerGrupo.setSelection(grupos.indexOf(grupo))
            etEjercicios.setText(ejercicios)

            btnGuardar.text = "ACTUALIZAR RUTINA"
        }

        btnGuardar.setOnClickListener {

            val dia = spinnerDia.selectedItem.toString()
            val grupo = spinnerGrupo.selectedItem.toString()
            val ejerciciosTexto = etEjercicios.text.toString()

            if (ejerciciosTexto.isEmpty()) {
                Toast.makeText(this, "Agrega ejercicios", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val ejercicios = ejerciciosTexto.split(",").map { it.trim() }

            val rutina = Rutina(dia, grupo, ejercicios)

            if (modoEdicion && posicion != -1) {
                // ✅ ACTUALIZA BIEN (GUARDA TAMBIÉN)
                RutinasManager.actualizarRutina(posicion, rutina, this)
                Toast.makeText(this, "Rutina actualizada", Toast.LENGTH_SHORT).show()
            } else {
                // ✅ CREA BIEN (GUARDA TAMBIÉN)
                RutinasManager.agregarRutina(rutina, this)
                Toast.makeText(this, "Rutina guardada", Toast.LENGTH_SHORT).show()
            }

            finish()
        }
    }
}