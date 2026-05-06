package com.example.appgimnasiov2

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class EjerciciosActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicios)

        val dia = intent.getStringExtra("dia")

        val titulo = findViewById<TextView>(R.id.tvTituloDia)
        titulo.text = "Rutina de $dia"
    }
}