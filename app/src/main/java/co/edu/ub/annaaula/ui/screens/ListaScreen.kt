package co.edu.ub.annaaula.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.navigation.InfoModulo
import co.edu.ub.annaaula.ui.state.CrudUiState
import co.edu.ub.annaaula.ui.components.BarraSuperior
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import co.edu.ub.annaaula.ui.components.Cargando
import co.edu.ub.annaaula.ui.components.EncabezadoImagen
import co.edu.ub.annaaula.ui.components.MensajeError
import co.edu.ub.annaaula.ui.components.TarjetaResumen

/**
 * Lista de un módulo: encabezado con la ilustración del módulo, búsqueda, registros reales
 * del servidor (cada uno con su avatar) y botón para crear.
 */
@Composable
fun ListaScreen(
    info: InfoModulo,
    uiState: CrudUiState,
    onBusqueda: (String) -> Unit,
    onRetry: () -> Unit,
    onItemClick: (Int) -> Unit,
    onNuevo: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize().imePadding(),
        topBar = {
            BarraSuperior(
                titulo = info.titulo,
                onBack = onBack,
                subtitulo = when {
                    uiState.cargando -> "Cargando..."
                    uiState.lista.size == 1 -> "1 registro en el servidor"
                    else -> "${uiState.lista.size} registros en el servidor"
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onNuevo,
                icon = { Icon(Icons.Filled.Add, contentDescription = null) },
                text = { Text("${info.nuevo} ${info.singular}") }
            )
        }
    ) { innerPadding ->
        // Todo va en una sola LazyColumn para que el encabezado también se desplace.
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 88.dp)
        ) {
            item { EncabezadoImagen(info.imagen, info.titulo, info.descripcion, alto = 112.dp) }
            item {
                OutlinedTextField(
                    value = uiState.busqueda,
                    onValueChange = onBusqueda,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text("Buscar en ${info.titulo.lowercase()}") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    shape = RoundedCornerShape(18.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                    )
                )
            }

            when {
                uiState.cargando && uiState.lista.isEmpty() -> item { Cargando() }
                uiState.error != null -> item { MensajeError(uiState.error, onRetry) }
                uiState.lista.isEmpty() -> item {
                    Text(
                        text = if (uiState.busqueda.isBlank()) "Todavía no hay registros. Toca \"${info.nuevo}\" para crear el primero."
                        else "No hay resultados para \"${uiState.busqueda}\".",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(vertical = 16.dp)
                    )
                }
                else -> items(uiState.lista, key = { it.id }) { item ->
                    TarjetaResumen(item, info.icono, info.imagen) { onItemClick(item.id) }
                }
            }
        }
    }
}
