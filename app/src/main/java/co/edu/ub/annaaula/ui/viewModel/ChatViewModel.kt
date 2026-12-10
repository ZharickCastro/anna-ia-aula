package co.edu.ub.annaaula.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.ub.annaaula.data.remote.mensajeUsuario
import co.edu.ub.annaaula.domain.model.ConsultaInput
import co.edu.ub.annaaula.domain.usercase.CrearConsultaUseCase
import co.edu.ub.annaaula.domain.usercase.ListarEstudiantesUseCase
import co.edu.ub.annaaula.ui.state.ChatUiState
import co.edu.ub.annaaula.ui.state.Opcion
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val crearConsulta: CrearConsultaUseCase,
    private val listarEstudiantes: ListarEstudiantesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState = _uiState.asStateFlow()

    private var iniciado = false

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

    fun escribir(texto: String) = _uiState.update { it.copy(pregunta = texto, error = null) }

    fun elegirEstudiante(id: Int) = _uiState.update { it.copy(estudianteId = id, error = null) }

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

    fun nuevaConversacion() = _uiState.update { it.copy(conversacion = emptyList(), pregunta = "", error = null) }
}
