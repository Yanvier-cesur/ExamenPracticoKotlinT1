package com.example.examenpracticot1.provider

import com.example.examenpracticot1.R
import com.example.examenpracticot1.model.Incidencia

object IncidenciaProvider {
    fun cargarDatosEjemplo(): MutableList<Incidencia> = mutableListOf(
        Incidencia(1L, "Pantalla digital no conecta", "Aula 1", "No recibe señal HDMI.", "24/11/2026", "10:40", R.drawable.foto_pantalla_digital, false),
        Incidencia(2L, "Proyector sin imagen", "Aula 12", "El proyector no muestra señal desde el portátil del docente.", "23/11/2026", "19:25", R.drawable.foto_proyector, false),
        Incidencia(3L, "Impresora atascada", "Sala de profesores", "Papel atascado en bandeja 1.", "23/11/2026", "09:15", R.drawable.foto_impresora, true),
        Incidencia(4L, "Pizarra digital no responde", "Aula 5", "El táctil no responde en la zona inferior de la pizarra.", "24/11/2026", "10:45", R.drawable.foto_pantalla_digital, false),
        Incidencia(5L, "Windows no inicia", "Aula 3", "Se queda en pantalla de recuperación.", "22/11/2026", "11:20", R.drawable.foto_software, true),
        Incidencia(6L, "Ratón sin respuesta", "Aula 4", "No detecta el receptor USB.", "22/11/2026", "14:05", R.drawable.foto_periferico, false),
        Incidencia(7L, "Wi-Fi intermitente", "Laboratorio 2", "Se desconecta cada pocos minutos.", "23/11/2026", "12:10", R.drawable.foto_conexion, true),
        Incidencia(8L, "Monitor sin imagen", "Laboratorio 1", "LED encendido pero sin vídeo.", "22/11/2026", "15:30", R.drawable.foto_monitor, true)
    )
}