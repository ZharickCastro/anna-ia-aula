package co.edu.ub.annaaula.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.ub.annaaula.data.remote.mensajeUsuario
import co.edu.ub.annaaula.ui.state.CampoForm
import co.edu.ub.annaaula.ui.state.CrudUiState
import co.edu.ub.annaaula.ui.state.Opcion
import co.edu.ub.annaaula.ui.state.Resumen
import co.edu.ub.annaaula.ui.state.SeccionRelacionada
import co.edu.ub.annaaula.ui.state.TipoCampo
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class CrudViewModel<T> : ViewModel() {

    private val _uiState = MutableStateFlow(CrudUiState())
    val uiState = _uiState.asStateFlow()

    abstract val campos: List<CampoForm>

    protected abstract suspend fun listar(busqueda: String): List<T>
    protected abstract suspend fun obtener(id: Int): T
    protected abstract suspend fun crear(valores: Map<String, String>): T
    protected abstract suspend fun actualizar(id: Int, valores: Map<String, String>): T
    protected abstract suspend fun eliminarRegistro(id: Int)

    protected abstract fun idDe(item: T): Int
    protected abstract fun resumen(item: T): Resumen
    protected abstract fun tituloDe(item: T): String
    protected abstract fun filas(item: T): List<Pair<String, String>>
    protected abstract fun valoresDe(item: T): Map<String, String>

    protected open suspend fun opcionesFormulario(): Map<String, List<Opcion>> = emptyMap()

    protected open suspend fun relacionados(id: Int): List<SeccionRelacionada> = emptyList()

    protected open fun valoresIniciales(): Map<String, String> = emptyMap()

    open val textoGuardando: String = "Guardando..."

    private var busquedaJob: Job? = null


    fun cargarLista() {
        busquedaJob?.cancel()
        busquedaJob = viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            try {
                val items = listar(uiState.value.busqueda.trim())
                _uiState.update { it.copy(lista = items.map(::resumen), cargando = false, error = null) }
            } catch (e: Exception) {
                _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) }
            }
        }
    }

    fun cambiarBusqueda(texto: String) {
        _uiState.update { it.copy(busqueda = texto) }
        busquedaJob?.cancel()
        busquedaJob = viewModelScope.launch {
            delay(350)
            cargarLista()
        }
    }


    fun cargarDetalle(id: Int) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(cargandoDetalle = true, errorDetalle = null, imagenDetalle = null, filas = emptyList(), relacionados = emptyList())
            }
            try {
                val item = obtener(id)
                _uiState.update {
                    it.copy(tituloDetalle = tituloDe(item), imagenDetalle = resumen(item).imagen, filas = filas(item))
                }
                val secciones = relacionados(id)
                _uiState.update { it.copy(relacionados = secciones, cargandoDetalle = false) }
            } catch (e: Exception) {
                _uiState.update { it.copy(cargandoDetalle = false, errorDetalle = e.mensajeUsuario()) }
            }
        }
    }


    fun eliminar(id: Int, onEliminado: () -> Unit) {
        if (uiState.value.eliminando) return
        viewModelScope.launch {
            _uiState.update { it.copy(eliminando = true, errorDetalle = null) }
            try {
                eliminarRegistro(id)
                _uiState.update { it.copy(eliminando = false) }
                cargarLista()
                onEliminado()
            } catch (e: Exception) {
                _uiState.update { it.copy(eliminando = false, errorDetalle = e.mensajeUsuario()) }
            }
        }
    }


    fun prepararFormulario(id: Int?) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    editandoId = id, valores = valoresIniciales(), errorFormulario = null,
                    guardando = false, cargandoFormulario = true
                )
            }
            try {
                val opciones = opcionesFormulario()
                val valores = if (id != null) valoresDe(obtener(id)) else valoresIniciales()
                _uiState.update { it.copy(opciones = opciones, valores = valores, cargandoFormulario = false) }
            } catch (e: Exception) {
                _uiState.update { it.copy(cargandoFormulario = false, errorFormulario = e.mensajeUsuario()) }
            }
        }
    }

    fun cambiarValor(clave: String, valor: String) {
        _uiState.update { it.copy(valores = it.valores + (clave to valor), errorFormulario = null) }
    }

    private fun validar(): String? {
        val valores = uiState.value.valores
        for (campo in campos) {
            val v = valores[campo.clave]?.trim().orEmpty()
            if (v.isEmpty()) {
                if (campo.requerido) return "El campo ${campo.etiqueta} es obligatorio"
                continue
            }
            when (campo.tipo) {
                TipoCampo.ENTERO, TipoCampo.FK ->
                    if (v.toIntOrNull() == null) return "${campo.etiqueta} debe ser un número entero"
                TipoCampo.DECIMAL ->
                    if (v.replace(',', '.').toDoubleOrNull() == null) return "${campo.etiqueta} debe ser un número"
                TipoCampo.FECHA ->
                    if (!Regex("""\d{4}-\d{2}-\d{2}""").matches(v)) return "${campo.etiqueta} debe tener el formato AAAA-MM-DD"
                TipoCampo.OPCION ->
                    if (v !in campo.opciones) return "Elige una opción en ${campo.etiqueta}"
                else -> Unit
            }
        }
        return null
    }

    fun guardar(onGuardado: (Int) -> Unit) {
        val estado = uiState.value
        if (estado.guardando) return
        validar()?.let { error ->
            _uiState.update { it.copy(errorFormulario = error) }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(guardando = true, errorFormulario = null) }
            try {
                val item = estado.editandoId?.let { actualizar(it, estado.valores) } ?: crear(estado.valores)
                _uiState.update { it.copy(guardando = false) }
                cargarLista()
                onGuardado(idDe(item))
            } catch (e: Exception) {
                _uiState.update { it.copy(guardando = false, errorFormulario = e.mensajeUsuario()) }
            }
        }
    }
}
