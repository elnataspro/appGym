package com.example.appgimnasiov2

import android.content.Context

object RutinasManager {

    val lista = mutableListOf<Rutina>()

    // 🔥 AGREGAR
    fun agregarRutina(rutina: Rutina, context: Context) {
        lista.add(rutina)
        guardar(context)
    }

    // 🔥 ELIMINAR
    fun eliminarRutina(pos: Int, context: Context) {
        lista.removeAt(pos)
        guardar(context)
    }

    // 🔥 ACTUALIZAR
    fun actualizarRutina(pos: Int, rutina: Rutina, context: Context) {
        lista[pos] = rutina
        guardar(context)
    }

    // 💾 GUARDAR
    private fun guardar(context: Context) {
        val prefs = context.getSharedPreferences("rutinas", Context.MODE_PRIVATE)
        val editor = prefs.edit()

        val texto = lista.joinToString(";") {
            "${it.dia}|${it.grupoMuscular}|${it.ejercicios.joinToString(",")}"
        }

        editor.putString("datos", texto)
        editor.apply()
    }

    // 📥 CARGAR
    fun cargar(context: Context) {
        val prefs = context.getSharedPreferences("rutinas", Context.MODE_PRIVATE)
        val texto = prefs.getString("datos", "") ?: ""

        lista.clear()

        if (texto.isEmpty()) return

        val rutinas = texto.split(";")

        for (r in rutinas) {
            val partes = r.split("|")

            if (partes.size == 3) {
                val dia = partes[0]
                val grupo = partes[1]
                val ejercicios = partes[2].split(",")

                lista.add(Rutina(dia, grupo, ejercicios))
            }
        }
    }
}