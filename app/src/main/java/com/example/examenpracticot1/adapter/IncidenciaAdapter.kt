package com.example.examenpracticot1.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.examenpracticot1.R
import com.example.examenpracticot1.databinding.ItemIncidenciaBinding
import com.example.examenpracticot1.model.Incidencia

class IncidenciaAdapter(
    private val items: MutableList<Incidencia>,
    private val onClick: (Incidencia) -> Unit
) : RecyclerView.Adapter<IncidenciaAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemIncidenciaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemIncidenciaBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        val ctx = holder.binding.root.context

        holder.binding.ivTipo.setImageResource(item.imagen)
        holder.binding.tvTitulo.text = item.titulo
        holder.binding.tvEquipoAula.text = item.equipoAula
        holder.binding.tvFechaHora.text = ctx.getString(R.string.fecha_hora, item.fecha, item.hora)

        if (item.resuelta) {
            holder.binding.tvEstado.setText(R.string.texto_resuelta)
            holder.binding.tvEstado.backgroundTintList =
                ContextCompat.getColorStateList(ctx, R.color.estado_resuelta)
        } else {
            holder.binding.tvEstado.setText(R.string.texto_pendiente)
            holder.binding.tvEstado.backgroundTintList =
                ContextCompat.getColorStateList(ctx, R.color.estado_pendiente)
        }

        holder.binding.root.setOnClickListener { onClick(item) }
    }

    @SuppressLint("NotifyDataSetChanged")
    fun actualizarLista(nuevaLista: List<Incidencia>) {
        items.clear()
        items.addAll(nuevaLista)
        notifyDataSetChanged()
    }
}