package com.example.examenpracticot1.model

import java.io.Serializable
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter

data class Incidencia(
    val id: Long,
    val titulo: String,
    val equipoAula: String,
    val descripcion: String,
    val fecha: String,
    val hora: String,
    val imagen: Int,
    val resuelta: Boolean = false
) : Serializable {

    fun fechaHoraOrdenacion(): LocalDateTime {
        val f = LocalDate.parse(fecha, FORMATO_FECHA)
        val h = LocalTime.parse(hora, FORMATO_HORA)
        return LocalDateTime.of(f, h)
    }

    companion object {
        val FORMATO_FECHA: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
        val FORMATO_HORA: DateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm")
    }
}