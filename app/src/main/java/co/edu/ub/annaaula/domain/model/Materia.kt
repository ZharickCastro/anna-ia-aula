package co.edu.ub.annaaula.domain.model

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
