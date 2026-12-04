package co.edu.ub.annaaula.ui.state

import androidx.annotation.DrawableRes

/** Tipos de campo de los formularios (los mismos que valida el servidor). */
enum class TipoCampo { TEXTO, TEXTO_LARGO, ENTERO, DECIMAL, FECHA, OPCION, FK }

/** Un campo del formulario de un módulo. Para FK, las opciones salen del módulo relacionado (base de datos). */
data class CampoForm(
    val clave: String,
    val etiqueta: String,
    val tipo: TipoCampo,
    val requerido: Boolean = false,
    val opciones: List<String> = emptyList(),
    val ayuda: String? = null
)

/** Una opción de un selector de llave foránea: id real del registro y su nombre. */
data class Opcion(val id: Int, val nombre: String)

/** Cómo se muestra un registro en una lista. */
data class Resumen(
    val id: Int,
    val titulo: String,
    val subtitulo: String,
    val etiqueta: String? = null,
    @DrawableRes val imagen: Int? = null   // foto del registro (ej. la ilustración de una materia)
)

/** Registros de otro módulo relacionados con el que se está viendo (p. ej. las tareas de un estudiante). */
data class SeccionRelacionada(
    val titulo: String,
    val modulo: String,
    val items: List<Resumen>
)
