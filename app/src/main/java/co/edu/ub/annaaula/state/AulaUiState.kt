package co.edu.ub.annaaula.state

import co.edu.ub.annaaula.domain.model.Consulta
import co.edu.ub.annaaula.domain.model.EstadoServidor
import co.edu.ub.annaaula.domain.model.Materia

/*
 * Estados de las pantallas del aula (diseño de Ronaldo), cada una con datos reales del servidor.
 * Igual que CrudUiState: el ViewModel los cambia y la pantalla solo los lee.
 */

/** Chat con Anna: cada pregunta enviada se guarda como una consulta real (POST /api/v1/consultas). */
data class ChatUiState(
    val pregunta: String = "",
    val estudianteId: Int? = null,               // a nombre de quién queda la consulta
    val estudiantes: List<Opcion> = emptyList(), // solo el docente elige estudiante
    val conversacion: List<Consulta> = emptyList(), // lo que se ha preguntado en esta pantalla
    val enviando: Boolean = false,
    val error: String? = null
)

/** Mis consultas: las consultas del estudiante (GET /api/v1/consultas?estudianteId=). */
data class MisConsultasUiState(
    val consultas: List<Resumen> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null
)

/** Biblioteca: las materias reales del servidor (GET /api/v1/materias?q=). */
data class BibliotecaUiState(
    val busqueda: String = "",
    val materias: List<Materia> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null
)

/** Panel docente: números calculados con los grupos, estudiantes y consultas del docente. */
data class PanelDocenteUiState(
    val grupos: Int = 0,
    val estudiantes: Int = 0,
    val consultas: List<Consulta> = emptyList(),
    val estudiantesActivos: Int = 0,     // estudiantes con al menos una consulta
    val sinRespuesta: Int = 0,           // consultas que Anna no pudo responder
    val masPreguntan: List<Pair<String, Int>> = emptyList(), // estudiante -> cuántas consultas
    val soloSinRespuesta: Boolean = false,
    val cargando: Boolean = false,
    val error: String? = null
) {
    val visibles: List<Consulta>
        get() = if (soloSinRespuesta) consultas.filter { it.respuesta.isNullOrBlank() } else consultas
}

/** Configuración: estado real del servidor (GET /health). */
data class ConfiguracionUiState(
    val estado: EstadoServidor? = null,
    val cargando: Boolean = false,
    val error: String? = null
)
