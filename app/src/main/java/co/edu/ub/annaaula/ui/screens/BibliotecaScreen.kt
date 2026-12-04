package co.edu.ub.annaaula.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.R
import co.edu.ub.annaaula.ui.state.BibliotecaUiState
import co.edu.ub.annaaula.ui.components.BarraSuperior
import co.edu.ub.annaaula.ui.components.CampoTexto
import co.edu.ub.annaaula.ui.components.Cargando
import co.edu.ub.annaaula.ui.components.MensajeError
import co.edu.ub.annaaula.ui.components.TarjetaAula
import co.edu.ub.annaaula.ui.theme.Ciencias
import co.edu.ub.annaaula.ui.theme.Geografia
import co.edu.ub.annaaula.ui.theme.Historia
import co.edu.ub.annaaula.ui.theme.Literatura
import co.edu.ub.annaaula.ui.theme.Matematicas
import co.edu.ub.annaaula.ui.theme.Turquesa
import co.edu.ub.annaaula.ui.theme.Verde
import co.edu.ub.annaaula.ui.viewModel.imagenDeMateria

/**
 * Biblioteca (diseño de Ronaldo) con las materias REALES del módulo Materias.
 * Al tocar una materia se abre el chat con "Quiero aprender sobre <materia>".
 */
@Composable
fun BibliotecaScreen(
    uiState: BibliotecaUiState,
    onBuscar: (String) -> Unit,
    onRetry: () -> Unit,
    onMateria: (String) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize().imePadding(),
        topBar = {
            BarraSuperior(
                titulo = "Biblioteca",
                onBack = onBack,
                subtitulo = "${uiState.materias.size} materias disponibles sin conexión"
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("¡Elige una materia!", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text("Contenido educativo disponible sin conexión para aprender con Anna IA.")
            }
            item { CampoTexto(valor = uiState.busqueda, onCambio = onBuscar, etiqueta = "Buscar una materia…") }

            when {
                uiState.cargando && uiState.materias.isEmpty() -> item { Cargando() }
                uiState.error != null -> item { MensajeError(uiState.error, onRetry) }
                uiState.materias.isEmpty() -> item { Text("No hay materias que coincidan con tu búsqueda.") }
                else -> items(uiState.materias, key = { it.id }) { materia ->
                    val color = colorDeMateria(materia.nombre)
                    TarjetaAula(onClick = { onMateria("Quiero aprender sobre ${materia.nombre}") }) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Column(Modifier.weight(1.2f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(materia.nombre, color = color, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                materia.descripcion?.takeIf { it.isNotBlank() }?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
                                Text("● Disponible offline", color = Verde, style = MaterialTheme.typography.labelSmall)
                            }
                            Image(
                                painter = painterResource(id = imagenDeMateria(materia.nombre) ?: R.drawable.anna_logo),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.weight(1f).aspectRatio(4f / 3f).clip(RoundedCornerShape(12.dp))
                            )
                        }
                    }
                }
            }
        }
    }
}

/** Color de cada materia según su nombre real (los colores del diseño de Ronaldo). */
private fun colorDeMateria(nombre: String): Color {
    val n = nombre.lowercase()
    return when {
        "matem" in n -> Matematicas
        "cienc" in n || "natural" in n -> Ciencias
        "histor" in n || "social" in n -> Historia
        "geogr" in n -> Geografia
        "lengua" in n || "literat" in n || "castellano" in n || "lectura" in n -> Literatura
        else -> Turquesa
    }
}
