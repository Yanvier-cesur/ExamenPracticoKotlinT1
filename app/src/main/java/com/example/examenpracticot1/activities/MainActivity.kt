package com.example.examenpracticot1.activities

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.examenpracticot1.R
import com.example.examenpracticot1.adapter.IncidenciaAdapter
import com.example.examenpracticot1.databinding.ActivityMainBinding
import com.example.examenpracticot1.model.Incidencia
import com.example.examenpracticot1.provider.IncidenciaProvider
import com.example.examenpracticot1.util.EXTRA_INCIDENCIA
import com.example.examenpracticot1.util.obtenerIncidencia
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: IncidenciaAdapter
    private val incidencias = mutableListOf<Incidencia>()

    private val nuevaLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val nueva = result.data?.obtenerIncidencia() ?: return@registerForActivityResult
            val siguienteId = (incidencias.maxOfOrNull { it.id } ?: 0L) + 1L
            incidencias.add(nueva.copy(id = siguienteId))
            ordenarYActualizar()
            binding.rvIncidencias.scrollToPosition(0)
            Snackbar.make(binding.root, R.string.incidencia_guardada, Snackbar.LENGTH_SHORT).show()
        }
    }

    private val detalleLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val actualizada = result.data?.obtenerIncidencia() ?: return@registerForActivityResult
            val pos = incidencias.indexOfFirst { it.id == actualizada.id }
            if (pos >= 0) {
                incidencias[pos] = actualizada
                ordenarYActualizar()
                Snackbar.make(binding.root, R.string.estado_actualizado, Snackbar.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = getString(R.string.titulo_principal)
        supportActionBar?.subtitle = getString(R.string.subtitulo_principal)

        incidencias.addAll(IncidenciaProvider.cargarDatosEjemplo())

        adapter = IncidenciaAdapter(mutableListOf()) { incidencia ->
            val intent = Intent(this, IncidenciaDetalleActivity::class.java)
            intent.putExtra(EXTRA_INCIDENCIA, incidencia)
            detalleLauncher.launch(intent)
        }

        binding.rvIncidencias.layoutManager = LinearLayoutManager(this)
        binding.rvIncidencias.adapter = adapter
        ordenarYActualizar()

        binding.swipeRefresh.setOnRefreshListener {
            ordenarYActualizar()
            binding.swipeRefresh.isRefreshing = false
            Snackbar.make(binding.root, R.string.lista_actualizada, Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun ordenarYActualizar() {
        incidencias.sortWith(
            compareBy<Incidencia> { it.resuelta }
                .thenByDescending { it.fechaHoraOrdenacion() }
        )
        adapter.actualizarLista(incidencias)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_nueva_incidencia -> {
                nuevaLauncher.launch(Intent(this, NuevaIncidenciaActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}