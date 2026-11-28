package co.edu.ub.annaaula.core.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.core.domain.CampoForm
import co.edu.ub.annaaula.core.domain.TipoCampo

/** Lista de un módulo: búsqueda, registros reales del servidor y botón para crear. */
@Composable
fun PantallaLista(
    titulo: String,
    uiState: CrudUiState,
    textoNuevo: String,
    onBusqueda: (String) -> Unit,
    onRetry: () -> Unit,
    onItemClick: (Int) -> Unit,
    onNuevo: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize().imePadding(),
        topBar = { BarraSuperior(titulo, onBack) },
        floatingActionButton = {
            ExtendedFloatingActionButton(onClick = onNuevo) { Text("+ $textoNuevo") }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CampoTexto(valor = uiState.busqueda, onCambio = onBusqueda, etiqueta = "Buscar")
            when {
                uiState.cargando && uiState.lista.isEmpty() -> Cargando()
                uiState.error != null -> MensajeError(uiState.error, onRetry)
                uiState.lista.isEmpty() -> Text(
                    text = if (uiState.busqueda.isBlank()) "Todavía no hay registros. Toca \"+ $textoNuevo\" para crear el primero."
                    else "No hay resultados para \"${uiState.busqueda}\".",
                    modifier = Modifier.padding(vertical = 16.dp)
                )
                else -> LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(bottom = 88.dp)
                ) {
                    items(uiState.lista, key = { it.id }) { item ->
                        TarjetaResumen(item) { onItemClick(item.id) }
                    }
                }
            }
        }
    }
}

/** Detalle de un registro, sus registros relacionados y los botones Editar / Eliminar. */
@Composable
fun PantallaDetalle(
    titulo: String,
    uiState: CrudUiState,
    onRetry: () -> Unit,
    onEditar: () -> Unit,
    onEliminar: () -> Unit,
    onRelacionadoClick: (modulo: String, id: Int) -> Unit,
    onBack: () -> Unit
) {
    var confirmar by remember { mutableStateOf(false) }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { BarraSuperior(titulo, onBack) }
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
                Text(uiState.tituloDetalle, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                uiState.filas.forEach { (etiqueta, valor) -> FilaDato(etiqueta, valor) }

                // El error del borrado (p. ej. "tiene 2 docentes asociados") se muestra aquí.
                uiState.errorDetalle?.let { MensajeError(it) }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    Button(onClick = onEditar, modifier = Modifier.weight(1f)) { Text("Editar") }
                    OutlinedButton(
                        onClick = { confirmar = true },
                        enabled = !uiState.eliminando,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
                    ) { Text(if (uiState.eliminando) "Eliminando..." else "Eliminar") }
                }

                uiState.relacionados.forEach { seccion ->
                    Text(
                        "${seccion.titulo} (${seccion.items.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                    if (seccion.items.isEmpty()) Text("Sin registros")
                    seccion.items.forEach { item ->
                        TarjetaResumen(item) { onRelacionadoClick(seccion.modulo, item.id) }
                    }
                }
            }
        }
    }

    if (confirmar) {
        AlertDialog(
            onDismissRequest = { confirmar = false },
            title = { Text("¿Eliminar?") },
            text = { Text("Se eliminará \"${uiState.tituloDetalle}\" de la base de datos. Esta acción no se puede deshacer.") },
            confirmButton = {
                TextButton(onClick = { confirmar = false; onEliminar() }) {
                    Text("Eliminar", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = { TextButton(onClick = { confirmar = false }) { Text("Cancelar") } }
        )
    }
}

/** Formulario para crear o editar. Los campos se arman con la lista de CampoForm del módulo. */
@Composable
fun PantallaFormulario(
    titulo: String,
    campos: List<CampoForm>,
    uiState: CrudUiState,
    textoGuardando: String,
    onCambio: (String, String) -> Unit,
    onGuardar: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize().imePadding(),
        topBar = { BarraSuperior(titulo, onBack) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (uiState.cargandoFormulario) {
                Cargando()
                return@Column
            }
            campos.forEach { campo ->
                val valor = uiState.valores[campo.clave].orEmpty()
                val etiqueta = campo.etiqueta + if (campo.requerido) " *" else ""
                when (campo.tipo) {
                    TipoCampo.OPCION -> Selector(
                        etiqueta = etiqueta,
                        textoSeleccionado = valor,
                        opciones = campo.opciones.map { it to it },
                        onElegir = { onCambio(campo.clave, it) }
                    )
                    TipoCampo.FK -> {
                        val opciones = uiState.opciones[campo.clave].orEmpty()
                        Selector(
                            etiqueta = etiqueta,
                            textoSeleccionado = opciones.find { it.id.toString() == valor }?.nombre.orEmpty(),
                            opciones = opciones.map { it.id.toString() to it.nombre },
                            onElegir = { onCambio(campo.clave, it) },
                            vacio = "Primero crea registros en ${campo.etiqueta}"
                        )
                    }
                    TipoCampo.TEXTO_LARGO -> CampoTexto(valor, { onCambio(campo.clave, it) }, etiqueta, lineas = 3, ayuda = campo.ayuda)
                    TipoCampo.ENTERO -> CampoTexto(valor, { onCambio(campo.clave, it) }, etiqueta, teclado = KeyboardType.Number, ayuda = campo.ayuda)
                    TipoCampo.DECIMAL -> CampoTexto(valor, { onCambio(campo.clave, it) }, etiqueta, teclado = KeyboardType.Decimal, ayuda = campo.ayuda)
                    TipoCampo.FECHA -> CampoTexto(valor, { onCambio(campo.clave, it) }, etiqueta, teclado = KeyboardType.Number, ayuda = campo.ayuda ?: "AAAA-MM-DD")
                    TipoCampo.TEXTO -> CampoTexto(valor, { onCambio(campo.clave, it) }, etiqueta, ayuda = campo.ayuda)
                }
            }
            Text("* obligatorio", style = MaterialTheme.typography.bodySmall)

            uiState.errorFormulario?.let { MensajeError(it) }

            if (uiState.guardando) {
                Cargando(textoGuardando)
            } else {
                Button(onClick = onGuardar, modifier = Modifier.fillMaxWidth()) {
                    Text(if (uiState.editandoId == null) "Crear" else "Guardar cambios")
                }
            }
        }
    }
}
