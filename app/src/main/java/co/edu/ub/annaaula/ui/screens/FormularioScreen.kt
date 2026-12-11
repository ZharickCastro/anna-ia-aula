package co.edu.ub.annaaula.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.navigation.InfoModulo
import co.edu.ub.annaaula.ui.state.CampoForm
import co.edu.ub.annaaula.ui.state.CrudUiState
import co.edu.ub.annaaula.ui.state.TipoCampo
import co.edu.ub.annaaula.ui.components.BarraSuperior
import co.edu.ub.annaaula.ui.components.CampoTexto
import co.edu.ub.annaaula.ui.components.Cargando
import co.edu.ub.annaaula.ui.components.MensajeError
import co.edu.ub.annaaula.ui.components.Selector

/**
 * Formulario para crear o editar. Los campos se arman con la lista de CampoForm del módulo.
 * Arriba se ve la ilustración del módulo en círculo; mientras se guarda, también.
 */
@Composable
fun FormularioScreen(
    info: InfoModulo,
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
        topBar = { BarraSuperior(titulo, onBack, subtitulo = info.titulo) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ImagenCircular(info.imagen, 64.dp)
                Text(info.descripcion, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
            }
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
                // En consultas se ve la cara de Anna mientras "piensa" la respuesta.
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    ImagenCircular(info.imagen, 56.dp)
                    Column(Modifier.weight(1f)) { Cargando(textoGuardando) }
                }
            } else {
                Button(onClick = onGuardar, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Filled.Check, contentDescription = null)
                    Spacer(Modifier.size(8.dp))
                    Text(if (uiState.editandoId == null) "Crear" else "Guardar cambios")
                }
            }
        }
    }
}

/** Imagen recortada en círculo (clip + CircleShape), como los avatares de la galería. */
@Composable
private fun ImagenCircular(@DrawableRes imagen: Int, tamano: Dp) {
    Image(
        painter = painterResource(id = imagen),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = Modifier.size(tamano).clip(CircleShape)
    )
}
