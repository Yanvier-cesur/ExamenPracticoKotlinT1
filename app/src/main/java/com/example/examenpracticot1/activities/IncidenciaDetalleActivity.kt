package com.example.examenpracticot1.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.examenpracticot1.R
import com.example.examenpracticot1.databinding.ActivityIncidenciaDetalleBinding
import com.example.examenpracticot1.model.Incidencia
import com.example.examenpracticot1.util.EXTRA_INCIDENCIA
import com.example.examenpracticot1.util.obtenerIncidencia

class IncidenciaDetalleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityIncidenciaDetalleBinding
    private lateinit var incidencia: Incidencia

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityIncidenciaDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = getString(R.string.titulo_detalle)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val extra = intent.obtenerIncidencia()
        if (extra == null) {
            finish()
            return
        }
        incidencia = extra

        pintarDatos()

        binding.btnEstado.setOnClickListener {
            incidencia = incidencia.copy(resuelta = !incidencia.resuelta)
            pintarDatos()
            setResult(RESULT_OK, Intent().putExtra(EXTRA_INCIDENCIA, incidencia))
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    private fun pintarDatos() {
        binding.tvTitulo.text = incidencia.titulo
        binding.tvEquipo.text = getString(R.string.detalle_equipo_aula, incidencia.equipoAula)
        binding.tvFecha.text = getString(R.string.detalle_fecha, incidencia.fecha)
        binding.tvHora.text = getString(R.string.detalle_hora, incidencia.hora)
        binding.ivImagen.setImageResource(incidencia.imagen)
        binding.tvDescripcion.text = incidencia.descripcion

        if (incidencia.resuelta) {
            binding.tvEstado.setText(R.string.texto_resuelta)
            binding.tvEstado.backgroundTintList =
                ContextCompat.getColorStateList(this, R.color.estado_resuelta)
            binding.btnEstado.setText(R.string.marcar_pendiente)
        } else {
            binding.tvEstado.setText(R.string.texto_pendiente)
            binding.tvEstado.backgroundTintList =
                ContextCompat.getColorStateList(this, R.color.estado_pendiente)
            binding.btnEstado.setText(R.string.marcar_resuelta)
        }
    }
}