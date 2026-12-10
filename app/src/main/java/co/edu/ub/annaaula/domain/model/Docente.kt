package co.edu.ub.annaaula.domain.model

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

data class DocenteInput(
    val nombre: String,
    val documento: String,
    val telefono: String?,
    val especialidad: String?,
    val escuelaId: Int
)
