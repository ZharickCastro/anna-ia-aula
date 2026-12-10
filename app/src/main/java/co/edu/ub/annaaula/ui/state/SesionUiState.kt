package co.edu.ub.annaaula.ui.state

import co.edu.ub.annaaula.domain.model.RolUsuario
import co.edu.ub.annaaula.domain.model.Sesion

enum class Rol(val texto: String) { ESTUDIANTE("Estudiante"), DOCENTE("Docente") }

data class SesionUiState(
    val rol: Rol = Rol.ESTUDIANTE,
    val estudiantes: List<Opcion> = emptyList(),
    val estudianteElegido: Int? = null,
    val usuario: String = "",
    val clave: String = "",
    val cargando: Boolean = false,
    val ingresando: Boolean = false,
    val error: String? = null,

    val restaurando: Boolean = true,
    val sesion: Sesion? = null,
    val escalaTexto: Float = 1f
) {
    val iniciada: Boolean get() = sesion != null
    val nombre: String get() = sesion?.nombre.orEmpty()
    val esEstudiante: Boolean get() = sesion?.rol == RolUsuario.ESTUDIANTE
    val esAdmin: Boolean get() = sesion?.rol == RolUsuario.ADMIN
    val esDocente: Boolean get() = sesion != null && !esEstudiante
    val personaId: Int? get() = if (esEstudiante) sesion?.estudianteId else sesion?.docenteId
    val rolTexto: String get() = when (sesion?.rol) {
        RolUsuario.ADMIN -> "Administrador"
        RolUsuario.DOCENTE -> "Docente"
        else -> "Estudiante"
    }
    val nombreElegido: String get() = estudiantes.find { it.id == estudianteElegido }?.nombre.orEmpty()
}
