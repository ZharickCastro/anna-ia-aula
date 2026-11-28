package co.edu.ub.annaaula.modulos.consultas.domain.model

import co.edu.ub.annaaula.core.domain.Resumen
import co.edu.ub.annaaula.core.domain.soloFecha

/** Registro del módulo consultas, tal como lo guarda el servidor (tabla consultas). */
data class Consulta(
    val id: Int,
    val pregunta: String,
    val estudianteId: Int,
    val estudianteNombre: String?,
    val respuesta: String?,
    val fuentes: List<String>,
    val creadoEn: String,
    val actualizadoEn: String
)

/** Lo que se envía al crear o editar (POST y PUT). */
data class ConsultaInput(
    val pregunta: String,
    val estudianteId: Int
)

fun Consulta.resumen() = Resumen(
    id = id,
    titulo = pregunta,
    subtitulo = listOfNotNull(estudianteNombre, creadoEn.soloFecha()).joinToString(" · "),
    etiqueta = null
)
