package co.edu.ub.annaaula.domain.model

/** Registro del módulo grupos, tal como lo guarda el servidor (tabla grupos). */
data class Grupo(
    val id: Int,
    val nombre: String,
    val jornada: String,
    val anio: Int,
    val escuelaId: Int,
    val docenteId: Int,
    val escuelaNombre: String?,
    val docenteNombre: String?,
    val creadoEn: String,
    val actualizadoEn: String
)

/** Lo que se envía al crear o editar (POST y PUT). */
data class GrupoInput(
    val nombre: String,
    val jornada: String,
    val anio: Int,
    val escuelaId: Int,
    val docenteId: Int
)
