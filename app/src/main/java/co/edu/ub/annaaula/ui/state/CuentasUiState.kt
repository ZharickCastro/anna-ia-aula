package co.edu.ub.annaaula.ui.state

import co.edu.ub.annaaula.domain.model.Cuenta

data class CuentasUiState(
    val cuentas: List<Cuenta> = emptyList(),
    val docentesSinCuenta: List<Opcion> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null,
    val guardando: Boolean = false,
    val errorDialogo: String? = null,
    val mensaje: String? = null
)

data class CambiarClaveUiState(
    val actual: String = "",
    val nueva: String = "",
    val confirmar: String = "",
    val guardando: Boolean = false,
    val error: String? = null,
    val listo: Boolean = false
)
