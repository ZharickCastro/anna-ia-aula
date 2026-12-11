package co.edu.ub.annaaula.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.navigation.InfoModulo
import co.edu.ub.annaaula.navigation.Modulos
import co.edu.ub.annaaula.ui.state.CrudUiState
import co.edu.ub.annaaula.ui.components.BarraSuperior
import co.edu.ub.annaaula.ui.components.BurbujaAnna
import co.edu.ub.annaaula.ui.components.Cargando
import co.edu.ub.annaaula.ui.components.EncabezadoImagen
import co.edu.ub.annaaula.ui.components.FilaDato
import co.edu.ub.annaaula.ui.components.HojaEliminar
import co.edu.ub.annaaula.ui.components.MensajeError
import co.edu.ub.annaaula.ui.components.TarjetaResumen

/**
 * Detalle de un registro: encabezado con la ilustración del módulo, sus datos en una tarjeta,
 * los registros relacionados de otros módulos y los botones Editar / Eliminar.
 * Eliminar abre una hoja inferior (ModalBottomSheet) para confirmar.
 */
@Composable
fun DetalleScreen(
    info: InfoModulo,
    uiState: CrudUiState,
    onRetry: () -> Unit,
    onEditar: () -> Unit,
    onEliminar: () -> Unit,
    onRelacionadoClick: (modulo: String, id: Int) -> Unit,
    onBack: () -> Unit
) {
    // remember + mutableStateOf: estado local de la pantalla (¿se ve la hoja de eliminar?)
    var confirmar by remember { mutableStateOf(false) }
    // La imagen propia del registro (ej. la de Matemáticas) o, si no tiene, la del módulo.
    val imagen = uiState.imagenDetalle ?: info.imagen

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { BarraSuperior("Detalle de ${info.singular}", onBack, subtitulo = info.titulo) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (uiState.cargandoDetalle && uiState.filas.isEmpty()) {
                Cargando()
            } else if (uiState.filas.isEmpty() && uiState.errorDetalle != null) {
                MensajeError(uiState.errorDetalle, onRetry)
            } else {
                EncabezadoImagen(imagen, uiState.tituloDetalle, info.titulo)

                // Datos del registro. La respuesta de Anna se muestra como burbuja de chat.
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        uiState.filas.forEachIndexed { i, (etiqueta, valor) ->
                            if (i > 0) HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            if (etiqueta == "Respuesta de Anna") BurbujaAnna(valor) else FilaDato(etiqueta, valor)
                        }
                    }
                }

                // El error del borrado (p. ej. "tiene 2 docentes asociados") se muestra aquí.
                uiState.errorDetalle?.let { MensajeError(it) }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    Button(onClick = onEditar, modifier = Modifier.weight(1f)) {
                        Icon(Icons.Outlined.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.size(6.dp))
                        Text("Editar")
                    }
                    OutlinedButton(
                        onClick = { confirmar = true },
                        enabled = !uiState.eliminando,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
                    ) {
                        Icon(Icons.Outlined.Delete, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.size(6.dp))
                        Text(if (uiState.eliminando) "Eliminando..." else "Eliminar")
                    }
                }

                // Relaciones: registros de otros módulos que apuntan a este.
                uiState.relacionados.forEach { seccion ->
                    val otroModulo = Modulos.porRuta(seccion.modulo)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        Icon(otroModulo.icono, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(
                            "${seccion.titulo} (${seccion.items.size})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (seccion.items.isEmpty()) Text("Sin registros", color = MaterialTheme.colorScheme.outline)
                    seccion.items.forEach { item ->
                        TarjetaResumen(item, otroModulo.icono, otroModulo.imagen) { onRelacionadoClick(seccion.modulo, item.id) }
                    }
                }
            }
        }
    }

    if (confirmar) {
        HojaEliminar(
            nombre = uiState.tituloDetalle,
            imagen = imagen,
            onConfirmar = { confirmar = false; onEliminar() },
            onCancelar = { confirmar = false }
        )
    }
}
