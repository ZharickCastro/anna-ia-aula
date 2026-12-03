package co.edu.ub.annaaula.domain.model

/** Quién está conectado. El administrador (rector) además maneja las cuentas de los docentes. */
enum class RolUsuario { ESTUDIANTE, DOCENTE, ADMIN }

/** Sesión abierta en el servidor. Vence a las 8 horas (una jornada). */
data class Sesion(
    val rol: RolUsuario,
    val nombre: String,
    val docenteId: Int?,
    val estudianteId: Int?,
    val venceEn: String
)

/** Un estudiante en la lista pública de ingreso (solo id, nombre y grupo). */
data class EstudianteIngreso(
    val id: Int,
    val nombre: String,
    val grupoNombre: String?
)
