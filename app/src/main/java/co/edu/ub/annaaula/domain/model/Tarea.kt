package co.edu.ub.annaaula.domain.model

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
