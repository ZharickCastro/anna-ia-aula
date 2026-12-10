package co.edu.ub.annaaula.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.ub.annaaula.data.remote.mensajeUsuario
import co.edu.ub.annaaula.domain.usercase.CerrarSesionUseCase
import co.edu.ub.annaaula.domain.usercase.IngresarEstudianteUseCase
import co.edu.ub.annaaula.domain.usercase.IniciarSesionUseCase
import co.edu.ub.annaaula.domain.usercase.ListarEstudiantesIngresoUseCase
import co.edu.ub.annaaula.domain.usercase.ObservarSesionVencidaUseCase
import co.edu.ub.annaaula.domain.usercase.RestaurarSesionUseCase
import co.edu.ub.annaaula.ui.state.Opcion
import co.edu.ub.annaaula.ui.state.Rol
import co.edu.ub.annaaula.ui.state.SesionUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class SesionViewModel @Inject constructor(
    private val listarEstudiantes: ListarEstudiantesIngresoUseCase,
    private val ingresarEstudiante: IngresarEstudianteUseCase,
    private val iniciarSesion: IniciarSesionUseCase,
    private val restaurarSesion: RestaurarSesionUseCase,
    private val cerrarSesion: CerrarSesionUseCase,
    observarSesionVencida: ObservarSesionVencidaUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SesionUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val sesion = runCatching { restaurarSesion() }.getOrNull()
            _uiState.update { it.copy(sesion = sesion, restaurando = false) }
        }
        viewModelScope.launch {
            observarSesionVencida().collect {
                _uiState.update { it.copy(sesion = null, clave = "", error = "Tu sesión terminó. Vuelve a ingresar.") }
            }
        }
    }

    fun cargarEstudiantes() = viewModelScope.launch {
        _uiState.update { it.copy(cargando = true) }
        try {
            val lista = listarEstudiantes().map { e ->
                Opcion(e.id, listOfNotNull(e.nombre, e.grupoNombre).joinToString(" · "))
            }
            _uiState.update { it.copy(estudiantes = lista, cargando = false) }
        } catch (e: Exception) {
            _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) }
        }
    }

    fun elegirRol(rol: Rol) = _uiState.update { it.copy(rol = rol, error = null) }
    fun elegirEstudiante(id: Int) = _uiState.update { it.copy(estudianteElegido = id, error = null) }
    fun escribirUsuario(texto: String) = _uiState.update { it.copy(usuario = texto.take(40), error = null) }
    fun escribirClave(texto: String) = _uiState.update { it.copy(clave = texto.take(128), error = null) }

    fun entrar() {
        val estado = uiState.value
        if (estado.ingresando) return
        val falta = when {
            estado.rol == Rol.ESTUDIANTE && estado.estudianteElegido == null -> "Elige tu nombre de la lista"
            estado.rol == Rol.DOCENTE && (estado.usuario.isBlank() || estado.clave.isEmpty()) -> "Escribe tu usuario y tu contraseña"
            else -> null
        }
        if (falta != null) {
            _uiState.update { it.copy(error = falta) }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(ingresando = true, error = null) }
            try {
                val sesion = when (estado.rol) {
                    Rol.ESTUDIANTE -> ingresarEstudiante(estado.estudianteElegido!!)
                    Rol.DOCENTE -> iniciarSesion(estado.usuario, estado.clave)
                }
                _uiState.update { it.copy(sesion = sesion, ingresando = false, clave = "") }
            } catch (e: Exception) {
                _uiState.update { it.copy(ingresando = false, clave = "", error = e.mensajeUsuario()) }
            }
        }
    }

    fun salir() {
        viewModelScope.launch { runCatching { cerrarSesion() } }
        _uiState.update { SesionUiState(restaurando = false, escalaTexto = it.escalaTexto, rol = it.rol) }
    }

    fun cambiarEscala(escala: Float) = _uiState.update { it.copy(escalaTexto = escala) }
}
