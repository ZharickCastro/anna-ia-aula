package co.edu.ub.annaaula.domain.model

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

data class EstudianteInput(
    val nombre: String,
    val documento: String,
    val fechaNacimiento: String?,
    val acudiente: String?,
    val grupoId: Int
)
