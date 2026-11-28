package co.edu.ub.annaaula.modulos.tareas.domain.model

import co.edu.ub.annaaula.core.domain.Resumen
import co.edu.ub.annaaula.core.domain.soloFecha

/** Registro del módulo tareas, tal como lo guarda el servidor (tabla tareas). */
data class Tarea(
    val id: Int,
    val titulo: String,
    val descripcion: String?,
    val fechaEntrega: String,
    val estado: String,
    val nota: Double?,
    val estudianteId: Int,
    val materiaId: Int,
    val docenteId: Int,
    val estudianteNombre: String?,
    val materiaNombre: String?,
    val docenteNombre: String?,
    val creadoEn: String,
    val actualizadoEn: String
)

/** Lo que se envía al crear o editar (POST y PUT). */
data class TareaInput(
    val titulo: String,
    val descripcion: String?,
    val fechaEntrega: String,
    val estado: String,
    val nota: Double?,
    val estudianteId: Int,
    val materiaId: Int,
    val docenteId: Int
)

fun Tarea.resumen() = Resumen(
    id = id,
    titulo = titulo,
    subtitulo = listOfNotNull(estudianteNombre, materiaNombre, "Entrega: $fechaEntrega").joinToString(" · "),
    etiqueta = estado
)
