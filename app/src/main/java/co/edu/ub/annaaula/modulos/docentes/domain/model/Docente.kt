package co.edu.ub.annaaula.modulos.docentes.domain.model

import co.edu.ub.annaaula.core.domain.Resumen
import co.edu.ub.annaaula.core.domain.soloFecha

/** Registro del módulo docentes, tal como lo guarda el servidor (tabla docentes). */
data class Docente(
    val id: Int,
    val nombre: String,
    val documento: String,
    val telefono: String?,
    val especialidad: String?,
    val escuelaId: Int,
    val escuelaNombre: String?,
    val creadoEn: String,
    val actualizadoEn: String
)

/** Lo que se envía al crear o editar (POST y PUT). */
data class DocenteInput(
    val nombre: String,
    val documento: String,
    val telefono: String?,
    val especialidad: String?,
    val escuelaId: Int
)

fun Docente.resumen() = Resumen(
    id = id,
    titulo = nombre,
    subtitulo = listOfNotNull(escuelaNombre, especialidad).joinToString(" · "),
    etiqueta = null
)
