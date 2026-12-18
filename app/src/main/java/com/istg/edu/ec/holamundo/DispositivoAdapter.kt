package com.istg.edu.ec.holamundo

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class DispositivoAdapter(
    private val elementos: MutableList<Dispositivo>,
    private val onClick: (Dispositivo) -> Unit,
    private val onCountChanged: (Int) -> Unit
) : RecyclerView.Adapter<DispositivoAdapter.DispositivoViewHolder>() {

    inner class DispositivoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tarjeta: MaterialCardView = view.findViewById(R.id.cardDispositivo)
        val icono: TextView = view.findViewById(R.id.txtIconoDispositivo)
        val nombre: TextView = view.findViewById(R.id.txtNombreDispositivo)
        val descripcion: TextView = view.findViewById(R.id.txtDescripcionDispositivo)
        val categoria: TextView = view.findViewById(R.id.txtCategoriaDispositivo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DispositivoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dispositivo_card, parent, false)
        return DispositivoViewHolder(view)
    }

    override fun onBindViewHolder(holder: DispositivoViewHolder, position: Int) {
        val dispositivo = elementos[position]
        holder.icono.text = iconoPara(dispositivo.categoria, dispositivo.nombre)
        holder.nombre.text = dispositivo.nombre
        holder.descripcion.text = dispositivo.descripcion
        holder.categoria.text = dispositivo.categoria

        // Ejercicio de refuerzo 2: destacar equipos con pantalla grande.
        val nombreNormalizado = dispositivo.nombre.lowercase()
        val tienePantallaGrande = listOf(
            "tablet", "plegable", "televisor", "chromebook"
        ).any { nombreNormalizado.contains(it) }

        if (tienePantallaGrande) {
            holder.tarjeta.strokeColor =
                holder.itemView.context.getColor(R.color.colorDestacado)
            holder.tarjeta.strokeWidth =
                holder.itemView.context.resources.getDimensionPixelSize(R.dimen.borde_destacado)
        } else {
            holder.tarjeta.strokeColor =
                holder.itemView.context.getColor(R.color.borde_normal)
            holder.tarjeta.strokeWidth =
                holder.itemView.context.resources.getDimensionPixelSize(R.dimen.borde_normal)
        }

        holder.tarjeta.setOnClickListener { onClick(dispositivo) }
        holder.tarjeta.setOnLongClickListener {
            val actual = holder.bindingAdapterPosition
            if (actual != RecyclerView.NO_POSITION) {
                elementos.removeAt(actual)
                notifyItemRemoved(actual)
                onCountChanged(itemCount)
            }
            true
        }
    }

    override fun getItemCount(): Int = elementos.size

    fun agregar(dispositivo: Dispositivo) {
        elementos.add(0, dispositivo)
        notifyItemInserted(0)
        onCountChanged(itemCount)
    }

    private fun iconoPara(categoria: String, nombre: String): String {
        val texto = (categoria + " " + nombre).lowercase()
        return when {
            "laptop" in texto || "comput" in texto -> "💻"
            "teléfono" in texto || "movil" in texto || "móvil" in texto -> "📱"
            "tablet" in texto -> "📲"
            "monitor" in texto || "pantalla" in texto -> "🖥️"
            "teclado" in texto -> "⌨️"
            "mouse" in texto || "ratón" in texto -> "🖱️"
            "impresora" in texto -> "🖨️"
            "router" in texto || "red" in texto -> "📡"
            else -> "🔌"
        }
    }
}
