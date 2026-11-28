package co.edu.ub.annaaula.modulos.materias.domain.model

import co.edu.ub.annaaula.core.domain.Resumen
import co.edu.ub.annaaula.core.domain.soloFecha

/** Registro del módulo materias, tal como lo guarda el servidor (tabla materias). */
data class Materia(
    val id: Int,
    val nombre: String,
    val descripcion: String?,
    val creadoEn: String,
    val actualizadoEn: String
)

/** Lo que se envía al crear o editar (POST y PUT). */
data class MateriaInput(
    val nombre: String,
    val descripcion: String?
)

fun Materia.resumen() = Resumen(
    id = id,
    titulo = nombre,
    subtitulo = descripcion.orEmpty(),
    etiqueta = null
)
