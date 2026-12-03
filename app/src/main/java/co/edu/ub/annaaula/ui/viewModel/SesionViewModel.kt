package co.edu.ub.annaaula.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.ub.annaaula.data.remote.mensajeUsuario
import co.edu.ub.annaaula.domain.usecase.docentes.ListarDocentesUseCase
import co.edu.ub.annaaula.domain.usecase.estudiantes.ListarEstudiantesUseCase
import co.edu.ub.annaaula.state.Opcion
import co.edu.ub.annaaula.state.Rol
import co.edu.ub.annaaula.state.SesionUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Sesión de la app (pantalla de Ingreso). Vive mientras la app está abierta: AppNavigation lo
 * pide fuera del NavHost, así todas las pantallas saben quién entró.
 * La persona elige su nombre de la lista REAL de estudiantes o docentes del servidor.
 */
@HiltViewModel
class SesionViewModel @Inject constructor(
    private val listarEstudiantes: ListarEstudiantesUseCase,
    private val listarDocentes: ListarDocentesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SesionUiState())
    val uiState = _uiState.asStateFlow()

    private var cargaJob: Job? = null

    // 1) Trae del servidor los estudiantes o los docentes, según el rol elegido.
    //    La pantalla de Ingreso lo llama cada vez que se muestra (así aparece quien se acaba de registrar).
    fun cargarPersonas() {
        cargaJob?.cancel()
        cargaJob = viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            try {
                val personas = when (uiState.value.rol) {
                    Rol.ESTUDIANTE -> listarEstudiantes().map { Opcion(it.id, it.nombre) }
                    Rol.DOCENTE -> listarDocentes().map { Opcion(it.id, it.nombre) }
                }
                _uiState.update { it.copy(personas = personas, cargando = false) }
            } catch (e: Exception) {
                _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) }
            }
        }
    }

    // 2) Cambiar de rol borra la persona elegida y vuelve a cargar la lista.
    fun elegirRol(rol: Rol) {
        if (rol == uiState.value.rol) return
        _uiState.update { it.copy(rol = rol, personaId = null, personas = emptyList()) }
        cargarPersonas()
    }

    fun elegirPersona(id: Int) = _uiState.update { it.copy(personaId = id) }

    // 3) Entrar solo si eligió a alguien; Salir deja todo como al principio.
    fun entrar() {
        if (uiState.value.personaId != null) _uiState.update { it.copy(iniciada = true) }
    }

    fun salir() {
        _uiState.update { SesionUiState(escalaTexto = it.escalaTexto) }
    }

    // 4) Tamaño de letra de toda la app (Configuración).
    fun cambiarEscala(escala: Float) = _uiState.update { it.copy(escalaTexto = escala) }
}
