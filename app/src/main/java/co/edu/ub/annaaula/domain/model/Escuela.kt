package co.edu.ub.annaaula.domain.model

data class Escuela(
    val id: Int,
    val nombre: String,
    val municipio: String,
    val rancheria: String?,
    val creadoEn: String,
    val actualizadoEn: String
)

data class EscuelaInput(
    val nombre: String,
    val municipio: String,
    val rancheria: String?
)
