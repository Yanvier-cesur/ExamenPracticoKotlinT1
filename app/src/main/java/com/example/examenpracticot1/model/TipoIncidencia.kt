package com.example.examenpracticot1.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.examenpracticot1.R

enum class TipoIncidencia(
    @StringRes val etiqueta: Int,
    @DrawableRes val imagen: Int
) {
    PROYECTOR(R.string.tipo_proyector, R.drawable.foto_proyector),
    CONEXION(R.string.tipo_conexion, R.drawable.foto_conexion),
    IMPRESORA(R.string.tipo_impresora, R.drawable.foto_impresora),
    PANTALLA_DIGITAL(R.string.tipo_pantalla_digital, R.drawable.foto_pantalla_digital),
    SOFTWARE(R.string.tipo_software, R.drawable.foto_software),
    PERIFERICO(R.string.tipo_periferico, R.drawable.foto_periferico),
    MONITOR(R.string.tipo_monitor, R.drawable.foto_monitor)
}