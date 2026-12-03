package co.edu.ub.annaaula.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.ub.annaaula.data.remote.mensajeUsuario
import co.edu.ub.annaaula.domain.usecase.servidor.ConsultarEstadoServidorUseCase
import co.edu.ub.annaaula.state.ConfiguracionUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** Configuración: pregunta al servidor si está encendido, y si la biblioteca y Anna responden. */
@HiltViewModel
class ConfiguracionViewModel @Inject constructor(
    private val consultarEstado: ConsultarEstadoServidorUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ConfiguracionUiState())
    val uiState = _uiState.asStateFlow()

    init {
        comprobar()
    }

    fun comprobar() = viewModelScope.launch {
        _uiState.update { it.copy(cargando = true, error = null) }
        try {
            val estado = consultarEstado()
            _uiState.update { it.copy(estado = estado, cargando = false) }
        } catch (e: Exception) {
            _uiState.update { it.copy(estado = null, cargando = false, error = e.mensajeUsuario()) }
        }
    }
}
