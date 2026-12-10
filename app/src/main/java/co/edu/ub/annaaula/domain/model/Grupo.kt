package co.edu.ub.annaaula.domain.model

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

data class GrupoInput(
    val nombre: String,
    val jornada: String,
    val anio: Int,
    val escuelaId: Int,
    val docenteId: Int
)
