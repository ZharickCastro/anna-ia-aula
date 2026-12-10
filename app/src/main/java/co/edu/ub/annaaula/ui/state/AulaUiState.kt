package co.edu.ub.annaaula.ui.state

import co.edu.ub.annaaula.domain.model.Consulta
import co.edu.ub.annaaula.domain.model.EstadoServidor
import co.edu.ub.annaaula.domain.model.Materia


data class ChatUiState(
    val pregunta: String = "",
    val estudianteId: Int? = null,
    val estudiantes: List<Opcion> = emptyList(),
    val conversacion: List<Consulta> = emptyList(),
    val enviando: Boolean = false,
    val error: String? = null
)

data class MisConsultasUiState(
    val consultas: List<Resumen> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null
)

data class BibliotecaUiState(
    val busqueda: String = "",
    val materias: List<Materia> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null
)

data class PanelDocenteUiState(
    val grupos: Int = 0,
    val estudiantes: Int = 0,
    val consultas: List<Consulta> = emptyList(),
    val estudiantesActivos: Int = 0,
    val sinRespuesta: Int = 0,
    val masPreguntan: List<Pair<String, Int>> = emptyList(),
    val soloSinRespuesta: Boolean = false,
    val cargando: Boolean = false,
    val error: String? = null
) {
    val visibles: List<Consulta>
        get() = if (soloSinRespuesta) consultas.filter { it.sinRespuesta } else consultas
}

data class ConfiguracionUiState(
    val estado: EstadoServidor? = null,
    val cargando: Boolean = false,
    val error: String? = null
)
