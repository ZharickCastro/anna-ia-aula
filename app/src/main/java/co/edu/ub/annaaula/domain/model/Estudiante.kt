package co.edu.ub.annaaula.domain.model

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
