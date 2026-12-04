package co.edu.ub.annaaula.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.ui.state.PanelDocenteUiState
import co.edu.ub.annaaula.ui.components.BarraSuperior
import co.edu.ub.annaaula.ui.components.Cargando
import co.edu.ub.annaaula.ui.components.MensajeError
import co.edu.ub.annaaula.ui.components.TarjetaAula
import co.edu.ub.annaaula.ui.components.TarjetaResumen
import co.edu.ub.annaaula.ui.theme.Naranja
import co.edu.ub.annaaula.ui.theme.Turquesa
import co.edu.ub.annaaula.ui.theme.Verde
import co.edu.ub.annaaula.ui.viewModel.resumen

/** Panel docente: qué preguntó su grupo y qué no pudo responder Anna, con datos del servidor. */
@Composable
fun PanelDocenteScreen(
    uiState: PanelDocenteUiState,
    nombre: String,
    onRetry: () -> Unit,
    onFiltro: () -> Unit,
    onConsulta: (Int) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { BarraSuperior("Panel docente", onBack, subtitulo = nombre) }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { Text("Qué preguntaron los estudiantes de tus grupos y qué no encontró la biblioteca.") }

            if (uiState.cargando) item { Cargando() }
            uiState.error?.let { item { MensajeError(it, onRetry) } }

            if (!uiState.cargando && uiState.error == null) {
                // Los números del panel, de 2 en 2.
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Numero(uiState.consultas.size, "Consultas del grupo", Naranja, Modifier.weight(1f))
                        Numero(uiState.estudiantesActivos, "Estudiantes activos de ${uiState.estudiantes}", Verde, Modifier.weight(1f))
                    }
                }
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Numero(uiState.sinRespuesta, "Sin respuesta en la biblioteca", MaterialTheme.colorScheme.error, Modifier.weight(1f))
                        Numero(uiState.grupos, "Grupos a tu cargo", Turquesa, Modifier.weight(1f))
                    }
                }

                if (uiState.masPreguntan.isNotEmpty()) item {
                    TarjetaAula {
                        Text("Quiénes más preguntan", fontWeight = FontWeight.Bold)
                        uiState.masPreguntan.forEach { (estudiante, total) ->
                            Row(Modifier.fillMaxWidth()) {
                                Text(estudiante, Modifier.weight(1f))
                                Text("$total", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Consultas", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f).padding(top = 12.dp))
                        FilterChip(selected = uiState.soloSinRespuesta, onClick = onFiltro, label = { Text("Solo sin respuesta") })
                    }
                }
                if (uiState.visibles.isEmpty()) item {
                    TarjetaAula {
                        Text(if (uiState.grupos == 0) "No tienes grupos asignados. Asígnalos en Gestión del aula > Grupos."
                             else "No hay consultas para mostrar.")
                    }
                }
                items(uiState.visibles, key = { it.id }) { consulta ->
                    TarjetaResumen(consulta.resumen(), Icons.Outlined.AutoAwesome) { onConsulta(consulta.id) }
                }
            }
        }
    }
}

/** Tarjeta con un número grande y lo que significa. */
@Composable
private fun Numero(valor: Int, texto: String, color: Color, modifier: Modifier = Modifier) {
    TarjetaAula(modifier) {
        Text("$valor", color = color, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text(texto, style = MaterialTheme.typography.bodySmall, minLines = 2)
    }
}
