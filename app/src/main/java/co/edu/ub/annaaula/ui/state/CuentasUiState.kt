package co.edu.ub.annaaula.ui.state

import co.edu.ub.annaaula.domain.model.Cuenta

/** Cuentas de los docentes (solo el administrador las ve). */
data class CuentasUiState(
    val cuentas: List<Cuenta> = emptyList(),
    val docentesSinCuenta: List<Opcion> = emptyList(),   // para el selector de "Nueva cuenta"
    val cargando: Boolean = false,
    val error: String? = null,
    val guardando: Boolean = false,
    val errorDialogo: String? = null,   // error dentro del diálogo abierto (crear o restablecer)
    val mensaje: String? = null         // "Cuenta creada", "Contraseña restablecida"...
)

/** Cambiar la propia contraseña (docente o administrador). */
data class CambiarClaveUiState(
    val actual: String = "",
    val nueva: String = "",
    val confirmar: String = "",
    val guardando: Boolean = false,
    val error: String? = null,
    val listo: Boolean = false
)
