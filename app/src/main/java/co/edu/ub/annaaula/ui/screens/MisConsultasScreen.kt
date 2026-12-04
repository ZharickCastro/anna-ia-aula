package co.edu.ub.annaaula.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.R
import co.edu.ub.annaaula.ui.state.MisConsultasUiState
import co.edu.ub.annaaula.ui.components.BarraSuperior
import co.edu.ub.annaaula.ui.components.Cargando
import co.edu.ub.annaaula.ui.components.EncabezadoImagen
import co.edu.ub.annaaula.ui.components.MensajeError
import co.edu.ub.annaaula.ui.components.TarjetaAula
import co.edu.ub.annaaula.ui.components.TarjetaResumen

/** Historial de preguntas del estudiante; al tocar una se abre su detalle en el módulo Consultas. */
@Composable
fun MisConsultasScreen(
    uiState: MisConsultasUiState,
    nombre: String,
    onRetry: () -> Unit,
    onConsulta: (Int) -> Unit,
    onPreguntar: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            BarraSuperior(
                titulo = "Mis consultas",
                onBack = onBack,
                subtitulo = when {
                    uiState.cargando -> "Cargando..."
                    uiState.consultas.size == 1 -> "1 pregunta de $nombre"
                    else -> "${uiState.consultas.size} preguntas de $nombre"
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item { EncabezadoImagen(R.drawable.anna_avatar, "Historial", "Las preguntas que le has hecho a Anna IA", alto = 120.dp) }
            when {
                uiState.cargando && uiState.consultas.isEmpty() -> item { Cargando() }
                uiState.error != null -> item { MensajeError(uiState.error, onRetry) }
                uiState.consultas.isEmpty() -> item {
                    TarjetaAula {
                        Text("Aún no has hecho consultas. Empieza preguntándole a Anna.")
                        Button(onClick = onPreguntar) { Text("Preguntar a Anna") }
                    }
                }
                else -> items(uiState.consultas, key = { it.id }) { consulta ->
                    TarjetaResumen(consulta, Icons.Outlined.AutoAwesome) { onConsulta(consulta.id) }
                }
            }
        }
    }
}
