package co.edu.ub.annaaula.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.ui.components.*
import co.edu.ub.annaaula.ui.state.EstadoMisTareas

@Composable
fun MisTareasScreen(estado: EstadoMisTareas, reintentar: () -> Unit, volver: () -> Unit) {
    Scaffold(topBar = { BarraSuperior(titulo = "Mis tareas", onBack = volver) }) { margen ->
        LazyColumn(Modifier.fillMaxSize().padding(margen), contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)) {
            when {
                estado.cargando -> item { Cargando() }
                estado.error != null -> item { MensajeError(estado.error, reintentar) }
                estado.tareas.isEmpty() -> item { Text("Todavía no tienes tareas asignadas.") }
                else -> items(estado.tareas, key = { it.id }) { tarea ->
                    TarjetaAula {
                        Text(tarea.titulo, style = MaterialTheme.typography.titleMedium)
                        Text(listOfNotNull(tarea.materiaNombre, tarea.estado).joinToString(" · "))
                        Text("Entrega: ${tarea.fechaEntrega}")
                        tarea.descripcion?.let { Text(it) }
                        tarea.nota?.let { Text("Nota: $it") }
                    }
                }
            }
        }
    }
}
