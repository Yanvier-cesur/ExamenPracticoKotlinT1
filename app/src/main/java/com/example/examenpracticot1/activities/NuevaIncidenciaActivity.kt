package com.example.examenpracticot1.activities

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import com.example.examenpracticot1.R
import com.example.examenpracticot1.databinding.ActivityNuevaIncidenciaBinding
import com.example.examenpracticot1.model.Incidencia
import com.example.examenpracticot1.model.TipoIncidencia
import com.example.examenpracticot1.util.EXTRA_INCIDENCIA
import com.google.android.material.snackbar.Snackbar
import java.time.LocalDate
import java.time.LocalTime

class NuevaIncidenciaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNuevaIncidenciaBinding
    private var fecha: LocalDate = LocalDate.now()
    private var hora: LocalTime = LocalTime.now().withSecond(0).withNano(0)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNuevaIncidenciaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = getString(R.string.titulo_nueva_incidencia)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        configurarSpinner()
        configurarFechaHora()
        configurarValidacion()

        binding.btnGuardar.setOnClickListener { guardarIncidencia() }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    private fun configurarSpinner() {
        val tipos = TipoIncidencia.entries
        val opciones = listOf(getString(R.string.seleccionar_tipo)) +
                tipos.map { getString(it.etiqueta) }

        binding.spTipo.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            opciones
        )

        binding.spTipo.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                if (position == 0) {
                    binding.ivPreview.setImageDrawable(null)
                } else {
                    binding.ivPreview.setImageResource(tipos[position - 1].imagen)
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                binding.ivPreview.setImageDrawable(null)
            }
        }
    }

    private fun configurarFechaHora() {
        actualizarTextoFechaHora()

        binding.btnFecha.setOnClickListener {
            DatePickerDialog(
                this,
                { _, year, month, dayOfMonth ->
                    fecha = LocalDate.of(year, month + 1, dayOfMonth)
                    actualizarTextoFechaHora()
                },
                fecha.year,
                fecha.monthValue - 1,
                fecha.dayOfMonth
            ).show()
        }

        binding.btnHora.setOnClickListener {
            TimePickerDialog(
                this,
                { _, hourOfDay, minute ->
                    hora = LocalTime.of(hourOfDay, minute)
                    actualizarTextoFechaHora()
                },
                hora.hour,
                hora.minute,
                true
            ).show()
        }
    }

    private fun actualizarTextoFechaHora() {
        binding.btnFecha.text = getString(R.string.fecha_boton, fecha.format(Incidencia.FORMATO_FECHA))
        binding.btnHora.text = getString(R.string.hora_boton, hora.format(Incidencia.FORMATO_HORA))
    }

    private fun configurarValidacion() {
        binding.etTitulo.doAfterTextChanged { binding.tilTitulo.error = null }
        binding.etEquipo.doAfterTextChanged { binding.tilEquipo.error = null }
        binding.etDescripcion.doAfterTextChanged { binding.tilDescripcion.error = null }
    }

    private fun guardarIncidencia() {
        val titulo = binding.etTitulo.text?.toString()?.trim().orEmpty()
        val equipo = binding.etEquipo.text?.toString()?.trim().orEmpty()
        val descripcion = binding.etDescripcion.text?.toString()?.trim().orEmpty()
        val posTipo = binding.spTipo.selectedItemPosition

        var valido = true
        if (titulo.isEmpty()) {
            binding.tilTitulo.error = getString(R.string.campo_obligatorio)
            valido = false
        }
        if (equipo.isEmpty()) {
            binding.tilEquipo.error = getString(R.string.campo_obligatorio)
            valido = false
        }
        if (descripcion.isEmpty()) {
            binding.tilDescripcion.error = getString(R.string.campo_obligatorio)
            valido = false
        }
        if (posTipo <= 0) {
            Snackbar.make(binding.root, R.string.error_tipo, Snackbar.LENGTH_SHORT).show()
            valido = false
        }
        if (!valido) return

        val tipoElegido = TipoIncidencia.entries[posTipo - 1]
        val nueva = Incidencia(
            id = 0L,
            titulo = titulo,
            equipoAula = equipo,
            descripcion = descripcion,
            fecha = fecha.format(Incidencia.FORMATO_FECHA),
            hora = hora.format(Incidencia.FORMATO_HORA),
            imagen = tipoElegido.imagen,
            resuelta = false
        )

        setResult(RESULT_OK, Intent().putExtra(EXTRA_INCIDENCIA, nueva))
        finish()
    }
}