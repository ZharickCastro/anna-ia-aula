package co.edu.ub.annaaula.core.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.ub.annaaula.core.domain.CampoForm
import co.edu.ub.annaaula.core.domain.Opcion
import co.edu.ub.annaaula.core.domain.Resumen
import co.edu.ub.annaaula.core.domain.SeccionRelacionada
import co.edu.ub.annaaula.core.domain.TipoCampo
import co.edu.ub.annaaula.core.network.mensajeUsuario
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CrudUiState(
    // Lista
    val lista: List<Resumen> = emptyList(),
    val busqueda: String = "",
    val cargando: Boolean = false,
    val error: String? = null,

    // Detalle
    val tituloDetalle: String = "",
    val filas: List<Pair<String, String>> = emptyList(),
    val relacionados: List<SeccionRelacionada> = emptyList(),
    val cargandoDetalle: Boolean = false,
    val errorDetalle: String? = null,
    val eliminando: Boolean = false,

    // Formulario (crear o editar)
    val editandoId: Int? = null,
    val valores: Map<String, String> = emptyMap(),
    val opciones: Map<String, List<Opcion>> = emptyMap(),
    val cargandoFormulario: Boolean = false,
    val guardando: Boolean = false,
    val errorFormulario: String? = null
)

/**
 * Lógica común de los 7 módulos. Cada módulo la extiende con SUS casos de uso
 * (Listar, Obtener, Crear, Actualizar y Eliminar), que llaman a la API real del servidor.
 */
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

    /** Opciones de los selectores de llave foránea, leídas de los otros módulos. */
    protected open suspend fun opcionesFormulario(): Map<String, List<Opcion>> = emptyMap()

    /** Registros de otros módulos que apuntan a este (se muestran en el detalle). */
    protected open suspend fun relacionados(id: Int): List<SeccionRelacionada> = emptyList()

    protected open fun valoresIniciales(): Map<String, String> = emptyMap()

    /** Texto que se muestra mientras se guarda (consultas: Anna está pensando). */
    open val textoGuardando: String = "Guardando..."

    private var busquedaJob: Job? = null

    // ---------- Lista (GET /api/v1/<modulo>) ----------

    fun cargarLista() {
        busquedaJob?.cancel()
        busquedaJob = viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            try {
                val items = listar(uiState.value.busqueda.trim())
                _uiState.update { it.copy(lista = items.map(::resumen), cargando = false) }
            } catch (e: Exception) {
                _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) }
            }
        }
    }

    fun cambiarBusqueda(texto: String) {
        _uiState.update { it.copy(busqueda = texto) }
        busquedaJob?.cancel()
        busquedaJob = viewModelScope.launch {
            delay(350) // espera a que la persona deje de escribir
            cargarLista()
        }
    }

    // ---------- Detalle (GET /api/v1/<modulo>/{id}) ----------

    fun cargarDetalle(id: Int) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(cargandoDetalle = true, errorDetalle = null, filas = emptyList(), relacionados = emptyList())
            }
            try {
                val item = obtener(id)
                _uiState.update { it.copy(tituloDetalle = tituloDe(item), filas = filas(item)) }
                val secciones = relacionados(id)
                _uiState.update { it.copy(relacionados = secciones, cargandoDetalle = false) }
            } catch (e: Exception) {
                _uiState.update { it.copy(cargandoDetalle = false, errorDetalle = e.mensajeUsuario()) }
            }
        }
    }

    // ---------- Borrar (DELETE /api/v1/<modulo>/{id}) ----------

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
                // Ej.: "No se puede eliminar: tiene 2 docentes asociados"
                _uiState.update { it.copy(eliminando = false, errorDetalle = e.mensajeUsuario()) }
            }
        }
    }

    // ---------- Formulario (POST y PUT) ----------

    /** id = null para crear; con id carga el registro para editarlo. */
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

    /** Revisión rápida antes de enviar; el servidor vuelve a validar todo. */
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
