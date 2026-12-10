package co.edu.ub.annaaula.ui.state

import androidx.annotation.DrawableRes

enum class TipoCampo { TEXTO, TEXTO_LARGO, ENTERO, DECIMAL, FECHA, OPCION, FK }

data class CampoForm(
    val clave: String,
    val etiqueta: String,
    val tipo: TipoCampo,
    val requerido: Boolean = false,
    val opciones: List<String> = emptyList(),
    val ayuda: String? = null
)

data class Opcion(val id: Int, val nombre: String)

data class Resumen(
    val id: Int,
    val titulo: String,
    val subtitulo: String,
    val etiqueta: String? = null,
    @DrawableRes val imagen: Int? = null
)

data class SeccionRelacionada(
    val titulo: String,
    val modulo: String,
    val items: List<Resumen>
)
