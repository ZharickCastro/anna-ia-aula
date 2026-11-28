package co.edu.ub.annaaula.modulos.estudiantes.domain.model

import co.edu.ub.annaaula.core.domain.Resumen
import co.edu.ub.annaaula.core.domain.soloFecha

/** Registro del módulo estudiantes, tal como lo guarda el servidor (tabla estudiantes). */
data class Estudiante(
    val id: Int,
    val nombre: String,
    val documento: String,
    val fechaNacimiento: String?,
    val acudiente: String?,
    val grupoId: Int,
    val grupoNombre: String?,
    val creadoEn: String,
    val actualizadoEn: String
)

/** Lo que se envía al crear o editar (POST y PUT). */
data class EstudianteInput(
    val nombre: String,
    val documento: String,
    val fechaNacimiento: String?,
    val acudiente: String?,
    val grupoId: Int
)

fun Estudiante.resumen() = Resumen(
    id = id,
    titulo = nombre,
    subtitulo = listOfNotNull("Doc. $documento", grupoNombre?.let { "Grupo $it" }).joinToString(" · "),
    etiqueta = null
)
