package com.example.appgimnasiov2

import android.view.*
import android.widget.ImageButton
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import android.content.Intent

class RutinaAdapter(
    private val lista: MutableList<Rutina>
) : RecyclerView.Adapter<RutinaAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvDia: TextView = view.findViewById(R.id.tvDia)
        val tvGrupo: TextView = view.findViewById(R.id.tvGrupo)
        val tvEjercicios: TextView = view.findViewById(R.id.tvEjercicios)
        val btnMenu: ImageButton = view.findViewById(R.id.btnMenu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_rutina, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val rutina = lista[position]

        holder.tvDia.text = rutina.dia
        holder.tvGrupo.text = rutina.grupoMuscular
        holder.tvEjercicios.text = rutina.ejercicios.joinToString(", ")

        // 🔥 MENÚ
        holder.btnMenu.setOnClickListener { view ->

            val popup = PopupMenu(view.context, holder.btnMenu)
            popup.menu.add("Editar")
            popup.menu.add("Eliminar")

            popup.setOnMenuItemClickListener { item ->
                when (item.title) {

                    "Eliminar" -> {
                        lista.removeAt(position)
                        notifyItemRemoved(position)
                        notifyItemRangeChanged(position, lista.size)
                        true
                    }

                    "Editar" -> {
                        val context = view.context

                        val intent = Intent(context, CrearRutinaActivity::class.java)

                        intent.putExtra("editar", true)
                        intent.putExtra("posicion", position)
                        intent.putExtra("dia", rutina.dia)
                        intent.putExtra("grupo", rutina.grupoMuscular)
                        intent.putExtra("ejercicios", rutina.ejercicios.joinToString(","))

                        context.startActivity(intent)

                        true
                    }

                    else -> false
                }
            }

            popup.show()
        }
    }

    override fun getItemCount(): Int = lista.size
}