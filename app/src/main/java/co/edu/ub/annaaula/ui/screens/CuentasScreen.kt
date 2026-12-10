package co.edu.ub.annaaula.ui.screens

import co.edu.ub.annaaula.ui.viewModel.CLAVE_MINIMA
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.domain.model.Cuenta
import co.edu.ub.annaaula.domain.model.RolUsuario
import co.edu.ub.annaaula.ui.state.CuentasUiState
import co.edu.ub.annaaula.ui.components.BarraSuperior
import co.edu.ub.annaaula.ui.components.CampoClave
import co.edu.ub.annaaula.ui.components.Cargando
import co.edu.ub.annaaula.ui.components.Etiqueta
import co.edu.ub.annaaula.ui.components.MensajeError
import co.edu.ub.annaaula.ui.components.Selector
import co.edu.ub.annaaula.ui.components.TarjetaAula

/** Qué diálogo está abierto: crear una cuenta, restablecer la contraseña de una o eliminarla. */
private sealed interface Dialogo {
    data object Nueva : Dialogo
    data class Restablecer(val cuenta: Cuenta) : Dialogo
    data class Eliminar(val cuenta: Cuenta) : Dialogo
}

/**
 * Cuentas de los docentes (solo administrador). Aquí se hace el "registro" y la "recuperación de
 * contraseña" del módulo de autenticación, pensados para una escuela sin internet: no hay correo,
 * el administrador entrega la contraseña en persona.
 */
@Composable
fun CuentasScreen(
    uiState: CuentasUiState,
    onRetry: () -> Unit,
    onCrear: (usuario: String, clave: String, docenteId: Int?, onListo: () -> Unit) -> Unit,
    onRestablecer: (id: Int, clave: String, onListo: () -> Unit) -> Unit,
    onEliminar: (id: Int) -> Unit,
    onLimpiarDialogo: () -> Unit,
    onBack: () -> Unit
) {
    var dialogo by remember { mutableStateOf<Dialogo?>(null) }
    val cerrar = { dialogo = null; onLimpiarDialogo() }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            BarraSuperior(
                titulo = "Cuentas de docentes",
                onBack = onBack,
                subtitulo = if (uiState.cargando) "Cargando..." else "${uiState.cuentas.size} cuentas con contraseña"
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { dialogo = Dialogo.Nueva },
                icon = { Icon(Icons.Filled.Add, contentDescription = null) },
                text = { Text("Nueva cuenta") }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 88.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Text("Cada docente entra con su usuario y su contraseña. Las contraseñas se guardan cifradas en el servidor de la escuela: nadie puede verlas, solo cambiarlas.")
            }
            uiState.mensaje?.let { item { Etiqueta(it) } }
            when {
                uiState.cargando && uiState.cuentas.isEmpty() -> item { Cargando() }
                uiState.error != null && uiState.cuentas.isEmpty() -> item { MensajeError(uiState.error, onRetry) }
                else -> items(uiState.cuentas, key = { it.id }) { cuenta ->
                    TarjetaAula {
                        Text(cuenta.usuario, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(cuenta.docenteNombre ?: "Administrador de la escuela")
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Etiqueta(if (cuenta.rol == RolUsuario.ADMIN) "Administrador" else "Docente")
                            if (cuenta.bloqueada) Etiqueta("Bloqueada por intentos", MaterialTheme.colorScheme.error)
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick = { dialogo = Dialogo.Restablecer(cuenta) }) { Text("Restablecer contraseña") }
                            // La cuenta del administrador no se puede borrar desde aquí (el servidor tampoco lo deja).
                            if (cuenta.rol != RolUsuario.ADMIN) {
                                OutlinedButton(
                                    onClick = { dialogo = Dialogo.Eliminar(cuenta) },
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
                                ) { Text("Eliminar") }
                            }
                        }
                    }
                }
            }
        }
    }

    when (val d = dialogo) {
        Dialogo.Nueva -> DialogoNuevaCuenta(uiState, onCancelar = cerrar) { usuario, clave, docenteId ->
            onCrear(usuario, clave, docenteId) { dialogo = null }
        }
        is Dialogo.Restablecer -> DialogoRestablecer(d.cuenta, uiState, onCancelar = cerrar) { clave ->
            onRestablecer(d.cuenta.id, clave) { dialogo = null }
        }
        is Dialogo.Eliminar -> AlertDialog(
            onDismissRequest = cerrar,
            title = { Text("¿Eliminar la cuenta ${d.cuenta.usuario}?") },
            text = { Text("${d.cuenta.docenteNombre ?: "El docente"} sigue registrado, pero ya no podrá ingresar con contraseña.") },
            confirmButton = { TextButton(onClick = { onEliminar(d.cuenta.id); dialogo = null }) { Text("Eliminar") } },
            dismissButton = { TextButton(onClick = cerrar) { Text("Cancelar") } }
        )
        null -> Unit
    }
}

@Composable
private fun DialogoNuevaCuenta(uiState: CuentasUiState, onCancelar: () -> Unit, onGuardar: (String, String, Int?) -> Unit) {
    var docenteId by remember { mutableStateOf<Int?>(null) }
    var usuario by remember { mutableStateOf("") }
    var clave by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text("Nueva cuenta de docente") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Selector(
                    etiqueta = "Docente",
                    textoSeleccionado = uiState.docentesSinCuenta.find { it.id == docenteId }?.nombre.orEmpty(),
                    opciones = uiState.docentesSinCuenta.map { it.id.toString() to it.nombre },
                    onElegir = { docenteId = it.toInt() },
                    vacio = "Todos los docentes ya tienen cuenta"
                )
                OutlinedTextField(
                    value = usuario,
                    onValueChange = { usuario = it.take(30) },
                    label = { Text("Usuario (ej. luzmarina)") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(autoCorrectEnabled = false)
                )
                CampoClave(valor = clave, onCambio = { clave = it }, etiqueta = "Contraseña (mínimo $CLAVE_MINIMA)")
                uiState.errorDialogo?.let { MensajeError(it) }
            }
        },
        confirmButton = {
            TextButton(onClick = { onGuardar(usuario, clave, docenteId) }, enabled = !uiState.guardando) {
                Text(if (uiState.guardando) "Guardando..." else "Crear")
            }
        },
        dismissButton = { TextButton(onClick = onCancelar) { Text("Cancelar") } }
    )
}

@Composable
private fun DialogoRestablecer(cuenta: Cuenta, uiState: CuentasUiState, onCancelar: () -> Unit, onGuardar: (String) -> Unit) {
    var clave by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text("Nueva contraseña para ${cuenta.usuario}") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("También se desbloquea la cuenta y se cierran sus sesiones abiertas.")
                CampoClave(valor = clave, onCambio = { clave = it }, etiqueta = "Nueva contraseña (mínimo $CLAVE_MINIMA)")
                uiState.errorDialogo?.let { MensajeError(it) }
            }
        },
        confirmButton = {
            TextButton(onClick = { onGuardar(clave) }, enabled = !uiState.guardando) {
                Text(if (uiState.guardando) "Guardando..." else "Restablecer")
            }
        },
        dismissButton = { TextButton(onClick = onCancelar) { Text("Cancelar") } }
    )
}
