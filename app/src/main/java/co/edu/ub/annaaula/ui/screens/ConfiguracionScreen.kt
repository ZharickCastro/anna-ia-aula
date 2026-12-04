package co.edu.ub.annaaula.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.ui.state.ConfiguracionUiState
import co.edu.ub.annaaula.ui.components.BarraSuperior
import co.edu.ub.annaaula.ui.components.Cargando
import co.edu.ub.annaaula.ui.components.Etiqueta
import co.edu.ub.annaaula.ui.components.FilaDato
import co.edu.ub.annaaula.ui.components.MensajeError
import co.edu.ub.annaaula.ui.components.TarjetaAula
import co.edu.ub.annaaula.di.NetworkModule
import kotlin.math.roundToInt

/**
 * Configuración: estado real del servidor (GET /health) y tamaño de la letra de toda la app.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ConfiguracionScreen(
    uiState: ConfiguracionUiState,
    escalaTexto: Float,
    onEscala: (Float) -> Unit,
    onComprobar: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { BarraSuperior("Configuración", onBack, subtitulo = "Personaliza tu experiencia con Anna IA") }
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
                Text("Servidor de la escuela", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                FilaDato("Dirección", NetworkModule.BASE_URL)
                when {
                    uiState.cargando -> Cargando("Comprobando...")
                    uiState.error != null -> MensajeError(uiState.error)
                    uiState.estado != null -> {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Etiqueta("Conectado")
                            EstadoServicio("Biblioteca", uiState.estado.biblioteca)
                            EstadoServicio("Anna IA", uiState.estado.anna)
                        }
                    }
                }
                OutlinedButton(onClick = onComprobar, enabled = !uiState.cargando) { Text("Comprobar de nuevo") }
            }

            TarjetaAula {
                Text("Tamaño de texto", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text("${(escalaTexto * 100).roundToInt()} %")
                Slider(value = escalaTexto, onValueChange = onEscala, valueRange = 0.9f..1.3f, steps = 3)
            }
        }
    }
}

/** Etiqueta verde si el servicio responde, roja si está apagado. */
@Composable
private fun EstadoServicio(nombre: String, encendido: Boolean) {
    Etiqueta(
        texto = if (encendido) "$nombre: encendida" else "$nombre: apagada",
        color = if (encendido) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.error
    )
}
