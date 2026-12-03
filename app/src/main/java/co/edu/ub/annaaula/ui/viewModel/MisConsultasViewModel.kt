package co.edu.ub.annaaula.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.ub.annaaula.data.remote.mensajeUsuario
import co.edu.ub.annaaula.domain.usecase.consultas.ListarConsultasUseCase
import co.edu.ub.annaaula.state.MisConsultasUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Historial de preguntas del estudiante que entró: GET /api/v1/consultas?estudianteId=<id>.
 * Es el mismo módulo Consultas, filtrado por la llave foránea estudianteId.
 */
@HiltViewModel
class MisConsultasViewModel @Inject constructor(
    private val listarConsultas: ListarConsultasUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(MisConsultasUiState())
    val uiState = _uiState.asStateFlow()

    fun cargar(estudianteId: Int) = viewModelScope.launch {
        _uiState.update { it.copy(cargando = true, error = null) }
        try {
            val consultas = listarConsultas(mapOf("estudianteId" to estudianteId.toString()))
            _uiState.update { it.copy(consultas = consultas.map { c -> c.resumen() }, cargando = false) }
        } catch (e: Exception) {
            _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) }
        }
    }
}
