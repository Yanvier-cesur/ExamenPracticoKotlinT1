package com.example.examenpracticot1.util

import android.content.Intent
import com.example.examenpracticot1.model.Incidencia

const val EXTRA_INCIDENCIA = "incidencia"

@Suppress("DEPRECATION")
fun Intent.obtenerIncidencia(): Incidencia? =
    getSerializableExtra(EXTRA_INCIDENCIA) as? Incidencia