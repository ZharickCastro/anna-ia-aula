package co.edu.ub.annaaula.state

/** Quién usa la app. El docente además ve el Panel docente. */
enum class Rol(val texto: String) { ESTUDIANTE("Estudiante"), DOCENTE("Docente") }

/**
 * Sesión de la app: con qué rol entró la persona y quién es. Las personas NO se escriben a mano:
 * se eligen de los estudiantes o docentes reales que están en el servidor.
 */
data class SesionUiState(
    val rol: Rol = Rol.ESTUDIANTE,
    val personas: List<Opcion> = emptyList(),   // estudiantes o docentes del servidor
    val personaId: Int? = null,                 // la persona elegida
    val cargando: Boolean = false,
    val error: String? = null,
    val iniciada: Boolean = false,              // ya tocó "Entrar"
    val escalaTexto: Float = 1f                 // tamaño de letra (Configuración)
) {
    val nombre: String get() = personas.find { it.id == personaId }?.nombre.orEmpty()
    val esDocente: Boolean get() = rol == Rol.DOCENTE
}
