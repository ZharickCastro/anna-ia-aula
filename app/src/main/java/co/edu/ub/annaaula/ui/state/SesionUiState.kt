package co.edu.ub.annaaula.ui.state

import co.edu.ub.annaaula.domain.model.RolUsuario
import co.edu.ub.annaaula.domain.model.Sesion

/** Pestaña de la pantalla de ingreso. El administrador (rector) entra por "Docente" con su usuario. */
enum class Rol(val texto: String) { ESTUDIANTE("Estudiante"), DOCENTE("Docente") }

/**
 * Estado de la sesión de toda la app.
 * - Estudiante: elige su nombre de la lista del servidor (sin contraseña: solo puede preguntar y ver lo suyo).
 * - Docente o administrador: usuario y contraseña, verificados en el servidor.
 */
data class SesionUiState(
    // Pantalla de ingreso
    val rol: Rol = Rol.ESTUDIANTE,
    val estudiantes: List<Opcion> = emptyList(),
    val estudianteElegido: Int? = null,
    val usuario: String = "",
    val clave: String = "",
    val cargando: Boolean = false,     // trayendo la lista de estudiantes
    val ingresando: Boolean = false,   // esperando la respuesta del servidor
    val error: String? = null,

    // Sesión abierta
    val restaurando: Boolean = true,   // revisando si quedó una sesión guardada en el celular
    val sesion: Sesion? = null,
    val escalaTexto: Float = 1f        // tamaño de letra (Configuración)
) {
    val iniciada: Boolean get() = sesion != null
    val nombre: String get() = sesion?.nombre.orEmpty()
    val esEstudiante: Boolean get() = sesion?.rol == RolUsuario.ESTUDIANTE
    val esAdmin: Boolean get() = sesion?.rol == RolUsuario.ADMIN
    /** Docente o administrador: pueden usar los 7 módulos. */
    val esDocente: Boolean get() = sesion != null && !esEstudiante
    /** El id del estudiante o del docente que entró (para Mis consultas y el Panel docente). */
    val personaId: Int? get() = if (esEstudiante) sesion?.estudianteId else sesion?.docenteId
    val rolTexto: String get() = when (sesion?.rol) {
        RolUsuario.ADMIN -> "Administrador"
        RolUsuario.DOCENTE -> "Docente"
        else -> "Estudiante"
    }
    val nombreElegido: String get() = estudiantes.find { it.id == estudianteElegido }?.nombre.orEmpty()
}
