package co.edu.ub.annaaula.modulos.escuelas.domain.model

import co.edu.ub.annaaula.core.domain.Resumen
import co.edu.ub.annaaula.core.domain.soloFecha

/** Registro del módulo escuelas, tal como lo guarda el servidor (tabla escuelas). */
data class Escuela(
    val id: Int,
    val nombre: String,
    val municipio: String,
    val rancheria: String?,
    val creadoEn: String,
    val actualizadoEn: String
)

/** Lo que se envía al crear o editar (POST y PUT). */
data class EscuelaInput(
    val nombre: String,
    val municipio: String,
    val rancheria: String?
)

fun Escuela.resumen() = Resumen(
    id = id,
    titulo = nombre,
    subtitulo = listOfNotNull(municipio, rancheria).joinToString(" · "),
    etiqueta = null
)
