package co.edu.ub.annaaula.domain.model

data class Materia(
    val id: Int,
    val nombre: String,
    val descripcion: String?,
    val creadoEn: String,
    val actualizadoEn: String
)

data class MateriaInput(
    val nombre: String,
    val descripcion: String?
)
