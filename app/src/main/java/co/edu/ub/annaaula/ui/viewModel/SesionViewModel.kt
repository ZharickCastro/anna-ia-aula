package co.edu.ub.annaaula.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.ub.annaaula.data.remote.mensajeUsuario
import co.edu.ub.annaaula.domain.usecase.auth.CerrarSesionUseCase
import co.edu.ub.annaaula.domain.usecase.auth.IngresarEstudianteUseCase
import co.edu.ub.annaaula.domain.usecase.auth.IniciarSesionUseCase
import co.edu.ub.annaaula.domain.usecase.auth.ListarEstudiantesIngresoUseCase
import co.edu.ub.annaaula.domain.usecase.auth.ObservarSesionVencidaUseCase
import co.edu.ub.annaaula.domain.usecase.auth.RestaurarSesionUseCase
import co.edu.ub.annaaula.state.Opcion
import co.edu.ub.annaaula.state.Rol
import co.edu.ub.annaaula.state.SesionUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Sesión de la app. Vive mientras la app está abierta: AppNavigation lo pide fuera del NavHost,
 * así todas las pantallas saben quién entró y con qué rol.
 * La seguridad de verdad está en el servidor: aquí solo se pide entrar y se guarda el resultado.
 */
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
        // 1) Al abrir la app: si quedó una sesión guardada y no ha vencido, se entra directo.
        viewModelScope.launch {
            val sesion = runCatching { restaurarSesion() }.getOrNull()
            _uiState.update { it.copy(sesion = sesion, restaurando = false) }
        }
        // 2) Si el servidor rechaza la sesión (venció a las 8 horas), se vuelve al ingreso.
        viewModelScope.launch {
            observarSesionVencida().collect {
                _uiState.update { it.copy(sesion = null, clave = "", error = "Tu sesión terminó. Vuelve a ingresar.") }
            }
        }
    }

    // 3) Lista pública de estudiantes (solo id, nombre y grupo).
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

    // 4) Lo que la persona elige o escribe en el ingreso.
    fun elegirRol(rol: Rol) = _uiState.update { it.copy(rol = rol, error = null) }
    fun elegirEstudiante(id: Int) = _uiState.update { it.copy(estudianteElegido = id, error = null) }
    fun escribirUsuario(texto: String) = _uiState.update { it.copy(usuario = texto.take(30), error = null) }
    fun escribirClave(texto: String) = _uiState.update { it.copy(clave = texto.take(100), error = null) }

    // 5) Entrar: el estudiante con su nombre; el docente con usuario y contraseña.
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
                // La contraseña se borra de la memoria apenas se usa.
                _uiState.update { it.copy(sesion = sesion, ingresando = false, clave = "") }
            } catch (e: Exception) {
                _uiState.update { it.copy(ingresando = false, clave = "", error = e.mensajeUsuario()) }
            }
        }
    }

    // 6) Salir: cierra la sesión en el servidor y en el celular.
    fun salir() {
        viewModelScope.launch { runCatching { cerrarSesion() } }
        _uiState.update { SesionUiState(restaurando = false, escalaTexto = it.escalaTexto, rol = it.rol, usuario = it.usuario) }
    }

    // 7) Tamaño de letra de toda la app (Configuración).
    fun cambiarEscala(escala: Float) = _uiState.update { it.copy(escalaTexto = escala) }
}
