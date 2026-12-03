package co.edu.ub.annaaula.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.ub.annaaula.data.remote.mensajeUsuario
import co.edu.ub.annaaula.domain.usecase.auth.CambiarClaveUseCase
import co.edu.ub.annaaula.state.CambiarClaveUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** El docente cambia su propia contraseña: tiene que escribir la actual. */
@HiltViewModel
class CambiarClaveViewModel @Inject constructor(
    private val cambiarClave: CambiarClaveUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CambiarClaveUiState())
    val uiState = _uiState.asStateFlow()

    fun escribirActual(t: String) = _uiState.update { it.copy(actual = t, error = null) }
    fun escribirNueva(t: String) = _uiState.update { it.copy(nueva = t, error = null) }
    fun escribirConfirmar(t: String) = _uiState.update { it.copy(confirmar = t, error = null) }

    fun guardar() {
        val e = uiState.value
        if (e.guardando) return
        val error = if (e.actual.isEmpty()) "Escribe tu contraseña actual" else errorDeClave(e.nueva, e.confirmar)
        if (error != null) {
            _uiState.update { it.copy(error = error) }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(guardando = true) }
            try {
                cambiarClave(e.actual, e.nueva)
                _uiState.update { CambiarClaveUiState(listo = true) }   // se borran las contraseñas de la memoria
            } catch (ex: Exception) {
                _uiState.update { it.copy(guardando = false, error = ex.mensajeUsuario()) }
            }
        }
    }
}
