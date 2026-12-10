package co.edu.ub.annaaula.domain.model

enum class RolUsuario { ESTUDIANTE, DOCENTE, ADMIN }

data class Sesion(
    val rol: RolUsuario,
    val nombre: String,
    val docenteId: Int?,
    val estudianteId: Int?,
    val venceEn: String
)

data class EstudianteIngreso(
    val id: Int,
    val nombre: String,
    val grupoNombre: String?
)
