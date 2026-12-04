package com.example.examenpracticot1.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.bumptech.glide.Glide
import com.example.examenpracticot1.R
import com.example.examenpracticot1.databinding.ItemIncidenciaBinding
import com.example.examenpracticot1.model.Incidencia

class IncidenciaViewHolder(view: View) : ViewHolder(view) {
    private val binding = ItemIncidenciaBinding.bind(view)

    fun render(incidencia: Incidencia, onClickListener: (Incidencia) -> Unit) {
        val context = itemView.context
        binding.tvTitulo.text = incidencia.titulo
        binding.tvEquipoAula.text = incidencia.equipoAula
        binding.tvFechaHora.text = context.getString(R.string.fecha_hora, incidencia.fecha, incidencia.hora)
        Glide.with(binding.ivTipo.context).load(incidencia.imagen).into(binding.ivTipo)

        if (incidencia.resuelta) {
            binding.tvEstado.setText(R.string.texto_resuelta)
            binding.tvEstado.setBackgroundResource(R.drawable.bg_estado_resuelta)
        } else {
            binding.tvEstado.setText(R.string.texto_pendiente)
            binding.tvEstado.setBackgroundResource(R.drawable.bg_estado)
        }

        itemView.setOnClickListener { onClickListener(incidencia) }
    }
}