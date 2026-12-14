package com.istg.edu.ec.holamundo

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class DispositivoAdapter(private val elementos: MutableList<Dispositivo>, private val onClick: (Dispositivo) -> Unit) : RecyclerView.Adapter<DispositivoAdapter.DispositivoViewHolder>() {
    inner class DispositivoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tarjeta: MaterialCardView = view.findViewById(R.id.cardDispositivo)
        val nombre: TextView = view.findViewById(R.id.txtNombreDispositivo)
        val descripcion: TextView = view.findViewById(R.id.txtDescripcionDispositivo)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DispositivoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_dispositivo_card, parent, false)
        return DispositivoViewHolder(view)
    }
    override fun onBindViewHolder(holder: DispositivoViewHolder, position: Int) {
        val dispositivo = elementos[position]
        holder.nombre.text = dispositivo.nombre
        holder.descripcion.text = dispositivo.descripcion
        holder.tarjeta.setOnClickListener { onClick(dispositivo) }
        holder.tarjeta.setOnLongClickListener {
            val actual = holder.bindingAdapterPosition
            if (actual != RecyclerView.NO_POSITION) {
                elementos.removeAt(actual)
                notifyItemRemoved(actual)
            }
            true
        }
    }
    override fun getItemCount(): Int = elementos.size
    fun agregar(dispositivo: Dispositivo) {
        elementos.add(0, dispositivo)
        notifyItemInserted(0)
    }
}
