package co.edu.ub.annaaula.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.ub.annaaula.data.remote.mensajeUsuario
import co.edu.ub.annaaula.domain.model.CuentaInput
import co.edu.ub.annaaula.domain.usecase.cuentas.CrearCuentaUseCase
import co.edu.ub.annaaula.domain.usecase.cuentas.EliminarCuentaUseCase
import co.edu.ub.annaaula.domain.usecase.cuentas.ListarCuentasUseCase
import co.edu.ub.annaaula.domain.usecase.cuentas.RestablecerClaveUseCase
import co.edu.ub.annaaula.domain.usecase.docentes.ListarDocentesUseCase
import co.edu.ub.annaaula.state.CuentasUiState
import co.edu.ub.annaaula.state.Opcion
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Cuentas de los docentes (registro y recuperación de contraseña sin internet):
 * el administrador crea la cuenta de cada docente y le restablece la contraseña si la olvida.
 */
@HiltViewModel
class CuentasViewModel @Inject constructor(
    private val listarCuentas: ListarCuentasUseCase,
    private val crearCuenta: CrearCuentaUseCase,
    private val restablecerClave: RestablecerClaveUseCase,
    private val eliminarCuenta: EliminarCuentaUseCase,
    private val listarDocentes: ListarDocentesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CuentasUiState())
    val uiState = _uiState.asStateFlow()

    init {
        cargar()
    }

    // 1) Cuentas existentes y docentes que todavía no tienen cuenta.
    fun cargar() = viewModelScope.launch {
        _uiState.update { it.copy(cargando = true, error = null) }
        try {
            val cuentas = listarCuentas()
            val conCuenta = cuentas.mapNotNull { it.docenteId }.toSet()
            val docentes = listarDocentes().filter { it.id !in conCuenta }.map { Opcion(it.id, it.nombre) }
            _uiState.update { it.copy(cuentas = cuentas, docentesSinCuenta = docentes, cargando = false) }
        } catch (e: Exception) {
            _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) }
        }
    }

    // 2) Crear la cuenta de un docente. onListo cierra el diálogo.
    fun crear(usuario: String, clave: String, docenteId: Int?, onListo: () -> Unit) {
        val error = when {
            docenteId == null -> "Elige el docente"
            else -> errorDeUsuario(usuario) ?: errorDeClave(clave)
        }
        if (error != null) {
            _uiState.update { it.copy(errorDialogo = error) }
            return
        }
        guardar("Cuenta de ${usuario.trim().lowercase()} creada", onListo) {
            crearCuenta(CuentaInput(usuario = usuario, clave = clave, docenteId = docenteId!!))
        }
    }

    // 3) Restablecer la contraseña (también desbloquea la cuenta y cierra sus sesiones).
    fun restablecer(id: Int, clave: String, onListo: () -> Unit) {
        errorDeClave(clave)?.let { e -> _uiState.update { it.copy(errorDialogo = e) }; return }
        guardar("Contraseña restablecida. Entrégasela al docente en persona.", onListo) { restablecerClave(id, clave) }
    }

    // 4) Eliminar una cuenta (el docente sigue registrado; solo pierde el acceso).
    fun eliminar(id: Int) = guardar("Cuenta eliminada", {}) { eliminarCuenta(id) }

    fun limpiarDialogo() = _uiState.update { it.copy(errorDialogo = null) }
    fun limpiarMensaje() = _uiState.update { it.copy(mensaje = null) }

    private fun guardar(mensaje: String, onListo: () -> Unit, accion: suspend () -> Unit) {
        if (uiState.value.guardando) return
        viewModelScope.launch {
            _uiState.update { it.copy(guardando = true, errorDialogo = null, error = null) }
            try {
                accion()
                _uiState.update { it.copy(guardando = false, mensaje = mensaje) }
                onListo()
                cargar()
            } catch (e: Exception) {
                _uiState.update { it.copy(guardando = false, errorDialogo = e.mensajeUsuario(), error = e.mensajeUsuario()) }
            }
        }
    }
}
