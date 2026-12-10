package co.edu.ub.annaaula.ui.screens

import co.edu.ub.annaaula.ui.viewModel.CLAVE_MINIMA
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.ui.state.CambiarClaveUiState
import co.edu.ub.annaaula.ui.components.BarraSuperior
import co.edu.ub.annaaula.ui.components.CampoClave
import co.edu.ub.annaaula.ui.components.Etiqueta
import co.edu.ub.annaaula.ui.components.MensajeError
import co.edu.ub.annaaula.ui.components.TarjetaAula

/** El docente cambia su contraseña. Se pide la actual para que nadie la cambie con el celular prestado. */
@Composable
fun CambiarClaveScreen(
    uiState: CambiarClaveUiState,
    onActual: (String) -> Unit,
    onNueva: (String) -> Unit,
    onConfirmar: (String) -> Unit,
    onGuardar: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize().imePadding(),
        topBar = { BarraSuperior("Cambiar contraseña", onBack, subtitulo = "Mínimo $CLAVE_MINIMA caracteres") }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TarjetaAula {
                if (uiState.listo) Etiqueta("Contraseña cambiada. Las otras sesiones abiertas se cerraron.")
                CampoClave(valor = uiState.actual, onCambio = onActual, etiqueta = "Contraseña actual")
                CampoClave(valor = uiState.nueva, onCambio = onNueva, etiqueta = "Contraseña nueva")
                CampoClave(valor = uiState.confirmar, onCambio = onConfirmar, etiqueta = "Repite la contraseña nueva")
                uiState.error?.let { MensajeError(it) }
                Button(onClick = onGuardar, enabled = !uiState.guardando, modifier = Modifier.fillMaxWidth()) {
                    Text(if (uiState.guardando) "Guardando..." else "Cambiar contraseña")
                }
            }
        }
    }
}
