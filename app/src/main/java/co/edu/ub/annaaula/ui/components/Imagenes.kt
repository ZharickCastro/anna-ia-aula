package co.edu.ub.annaaula.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteForever
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.R
import co.edu.ub.annaaula.ui.state.Resumen
import co.edu.ub.annaaula.ui.theme.VerdeClaro

// Componentes con imágenes (lo visto en la clase de la galería de fotos):
// Image + painterResource, ContentScale.Crop, clip(CircleShape), Brush y ModalBottomSheet.

/**
 * Encabezado con una ilustración de fondo y el título encima.
 * Un degradado (Brush) oscurece la parte de abajo para que el texto blanco se lea bien.
 */
@Composable
fun EncabezadoImagen(
    @DrawableRes imagen: Int,
    titulo: String,
    subtitulo: String? = null,
    alto: Dp = 160.dp
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(alto)
            .clip(RoundedCornerShape(20.dp))
    ) {
        Image(
            painter = painterResource(id = imagen),
            contentDescription = null,
            contentScale = ContentScale.Crop,       // llena el espacio recortando los bordes
            modifier = Modifier.matchParentSize()
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f))))
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            Text(titulo, color = Color.White, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            subtitulo?.let { Text(it, color = Color.White.copy(alpha = 0.9f), style = MaterialTheme.typography.bodyMedium) }
        }
    }
}

/**
 * Círculo a la izquierda de cada tarjeta de la lista:
 * - si el registro tiene imagen (una materia, una consulta a Anna), se ve la imagen recortada en círculo;
 * - si no, se ve la inicial del registro con el color del módulo.
 */
@Composable
fun AvatarRegistro(item: Resumen, icono: ImageVector?, tamano: Dp = 52.dp) {
    val color = MaterialTheme.colorScheme.primary
    if (item.imagen != null) {
        Image(
            painter = painterResource(id = item.imagen),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(tamano)
                .clip(CircleShape)
                .border(2.dp, color.copy(alpha = 0.4f), CircleShape)
        )
    } else {
        Box(
            modifier = Modifier
                .size(tamano)
                .clip(CircleShape)
                .background(color.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            val inicial = item.titulo.trim().firstOrNull()?.uppercase()
            if (inicial != null) {
                Text(inicial, color = color, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
            } else if (icono != null) {
                Icon(icono, contentDescription = null, tint = color)
            }
        }
    }
}

/** Respuesta de Anna como burbuja de chat, con su cara al lado (detalle de una consulta). */
@Composable
fun BurbujaAnna(texto: String) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.Top) {
        Image(
            painter = painterResource(id = R.drawable.anna_avatar),
            contentDescription = "Anna IA",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
        )
        Surface(
            color = VerdeClaro,
            shape = RoundedCornerShape(topStart = 4.dp, topEnd = 18.dp, bottomEnd = 18.dp, bottomStart = 18.dp),
            modifier = Modifier.weight(1f)
        ) {
            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Anna", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                Text(texto.ifBlank { "Todavía no hay respuesta." })
            }
        }
    }
}

/**
 * Hoja que sube desde abajo (ModalBottomSheet) para confirmar que se quiere eliminar un registro.
 * Reemplaza al diálogo de antes, igual que las hojas de "Compartir" e "Información" de la galería.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HojaEliminar(
    nombre: String,
    @DrawableRes imagen: Int,
    onConfirmar: () -> Unit,
    onCancelar: () -> Unit
) {
    val estadoHoja = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onCancelar,
        sheetState = estadoHoja,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(id = imagen),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(88.dp)
                    .clip(CircleShape)
            )
            Text("¿Eliminar \"$nombre\"?", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
            Text(
                "Se borrará de la base de datos del servidor de Anna IA. Esta acción no se puede deshacer.",
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
            Spacer(Modifier.height(4.dp))
            Button(
                onClick = onConfirmar,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Outlined.DeleteForever, contentDescription = null)
                Spacer(Modifier.size(8.dp))
                Text("Sí, eliminar")
            }
            OutlinedButton(onClick = onCancelar, modifier = Modifier.fillMaxWidth()) { Text("Cancelar") }
        }
    }
}
