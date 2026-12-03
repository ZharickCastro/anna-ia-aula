package co.edu.ub.annaaula.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.ub.annaaula.data.remote.mensajeUsuario
import co.edu.ub.annaaula.domain.usecase.materias.ListarMateriasUseCase
import co.edu.ub.annaaula.state.BibliotecaUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Biblioteca: las materias que la escuela registró en el módulo Materias (GET /api/v1/materias).
 * Si el docente crea una materia nueva, aparece aquí sin cambiar el código.
 */
@HiltViewModel
class BibliotecaViewModel @Inject constructor(
    private val listarMaterias: ListarMateriasUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(BibliotecaUiState())
    val uiState = _uiState.asStateFlow()

    private var busquedaJob: Job? = null

    init {
        cargar()
    }

    fun cargar() {
        busquedaJob?.cancel()
        busquedaJob = viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            try {
                val q = uiState.value.busqueda.trim()
                val materias = listarMaterias(if (q.isEmpty()) emptyMap() else mapOf("q" to q))
                _uiState.update { it.copy(materias = materias, cargando = false) }
            } catch (e: Exception) {
                _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) }
            }
        }
    }

    fun buscar(texto: String) {
        _uiState.update { it.copy(busqueda = texto) }
        busquedaJob?.cancel()
        busquedaJob = viewModelScope.launch {
            delay(350) // espera a que la persona deje de escribir
            cargar()
        }
    }
}
