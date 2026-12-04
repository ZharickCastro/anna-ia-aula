package co.edu.ub.annaaula.ui.state

import androidx.annotation.DrawableRes

/**
 * Estado de las pantallas de un módulo: TODO lo que la pantalla necesita para dibujarse.
 * El ViewModel es el único que lo cambia (con copy) y las pantallas solo lo leen; cuando
 * cambia, Compose vuelve a dibujar lo necesario.
 */
data class CrudUiState(
    // Lista
    val lista: List<Resumen> = emptyList(),
    val busqueda: String = "",
    val cargando: Boolean = false,
    val error: String? = null,

    // Detalle
    val tituloDetalle: String = "",
    @DrawableRes val imagenDetalle: Int? = null,   // imagen propia del registro, si tiene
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
