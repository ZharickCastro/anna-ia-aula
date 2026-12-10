package co.edu.ub.annaaula.ui.state

import androidx.annotation.DrawableRes

data class CrudUiState(
    val lista: List<Resumen> = emptyList(),
    val busqueda: String = "",
    val cargando: Boolean = false,
    val error: String? = null,

    val tituloDetalle: String = "",
    @DrawableRes val imagenDetalle: Int? = null,
    val filas: List<Pair<String, String>> = emptyList(),
    val relacionados: List<SeccionRelacionada> = emptyList(),
    val cargandoDetalle: Boolean = false,
    val errorDetalle: String? = null,
    val eliminando: Boolean = false,

    val editandoId: Int? = null,
    val valores: Map<String, String> = emptyMap(),
    val opciones: Map<String, List<Opcion>> = emptyMap(),
    val cargandoFormulario: Boolean = false,
    val guardando: Boolean = false,
    val errorFormulario: String? = null
)
