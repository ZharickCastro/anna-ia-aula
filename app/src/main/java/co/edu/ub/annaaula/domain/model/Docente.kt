package co.edu.ub.annaaula.domain.model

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
