package co.edu.ub.annaaula.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.ub.annaaula.data.remote.mensajeUsuario
import co.edu.ub.annaaula.domain.model.ConsultaInput
import co.edu.ub.annaaula.domain.usecase.consultas.CrearConsultaUseCase
import co.edu.ub.annaaula.domain.usecase.estudiantes.ListarEstudiantesUseCase
import co.edu.ub.annaaula.state.ChatUiState
import co.edu.ub.annaaula.state.Opcion
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Chat con Anna IA. Cada pregunta se envía con CrearConsultaUseCase (POST /api/v1/consultas):
 * el servidor le pregunta a Anna, guarda la respuesta y sus fuentes, y devuelve la consulta.
 * Por eso todo lo que se pregunta aquí aparece después en "Mis consultas" y en el módulo Consultas.
 */
@HiltViewModel
class ChatViewModel @Inject constructor(
    private val crearConsulta: CrearConsultaUseCase,
    private val listarEstudiantes: ListarEstudiantesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState = _uiState.asStateFlow()

    private var iniciado = false

    /**
     * 1) Se llama una vez al abrir la pantalla.
     * - Estudiante: la consulta queda a su nombre.
     * - Docente (estudianteId = null): elige a nombre de qué estudiante pregunta.
     */
    fun iniciar(estudianteId: Int?, preguntaInicial: String) {
        if (iniciado) return
        iniciado = true
        _uiState.update { it.copy(estudianteId = estudianteId, pregunta = preguntaInicial) }
        if (estudianteId == null) cargarEstudiantes()
    }

    private fun cargarEstudiantes() = viewModelScope.launch {
        try {
            val estudiantes = listarEstudiantes().map { Opcion(it.id, it.nombre) }
            _uiState.update { it.copy(estudiantes = estudiantes) }
        } catch (e: Exception) {
            _uiState.update { it.copy(error = e.mensajeUsuario()) }
        }
    }

    // 2) Lo que escribe o elige la persona.
    fun escribir(texto: String) = _uiState.update { it.copy(pregunta = texto, error = null) }

    fun elegirEstudiante(id: Int) = _uiState.update { it.copy(estudianteId = id, error = null) }

    // 3) Enviar: crea la consulta real y la agrega a la conversación con la respuesta de Anna.
    fun enviar() {
        val estado = uiState.value
        val pregunta = estado.pregunta.trim()
        val estudianteId = estado.estudianteId
        when {
            estado.enviando -> return
            pregunta.length < 3 -> { _uiState.update { it.copy(error = "Escribe una pregunta un poco más larga.") }; return }
            estudianteId == null -> { _uiState.update { it.copy(error = "Elige el estudiante que pregunta.") }; return }
        }
        viewModelScope.launch {
            _uiState.update { it.copy(enviando = true, error = null) }
            try {
                val consulta = crearConsulta(ConsultaInput(pregunta = pregunta, estudianteId = estudianteId!!))
                _uiState.update { it.copy(enviando = false, pregunta = "", conversacion = it.conversacion + consulta) }
            } catch (e: Exception) {
                _uiState.update { it.copy(enviando = false, error = e.mensajeUsuario()) }
            }
        }
    }

    // 4) "Nueva consulta": limpia la pantalla (lo ya preguntado sigue guardado en el servidor).
    fun nuevaConversacion() = _uiState.update { it.copy(conversacion = emptyList(), pregunta = "", error = null) }
}
