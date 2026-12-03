package co.edu.ub.annaaula.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.R
import co.edu.ub.annaaula.navigation.InfoModulo
import co.edu.ub.annaaula.ui.components.BarraSuperior
import co.edu.ub.annaaula.ui.components.DestinoMenu
import co.edu.ub.annaaula.ui.components.MenuAnna
import co.edu.ub.annaaula.ui.components.TarjetaAula
import co.edu.ub.annaaula.ui.theme.Naranja
import co.edu.ub.annaaula.ui.theme.NaranjaClaro
import co.edu.ub.annaaula.ui.theme.Verde

/**
 * Pantalla de inicio (une el diseño de Ronaldo con los módulos):
 *  - saludo de Anna con el nombre de quien entró,
 *  - accesos rápidos (chat, biblioteca, mis consultas o panel docente),
 *  - preguntas para empezar, que abren el chat con la pregunta escrita,
 *  - "Gestión del aula" (solo docente y administrador): los 7 módulos en una cuadrícula de 2 columnas.
 * El menú ☰ de la barra lleva a todas las secciones y a Salir.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InicioScreen(
    nombre: String,
    rolTexto: String,
    esEstudiante: Boolean,
    esAdmin: Boolean,
    modulos: List<InfoModulo>,
    onModulo: (InfoModulo) -> Unit,
    onDestino: (DestinoMenu) -> Unit,
    onPregunta: (String) -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            BarraSuperior(
                titulo = "Anna IA Aula",
                subtitulo = "$rolTexto · $nombre",
                imagen = R.drawable.anna_avatar,
                acciones = { MenuAnna(esEstudiante, esAdmin, onDestino) }
            )
        }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // span = 2: ocupa todo el ancho
            item(span = { GridItemSpan(2) }) { SaludoAnna(nombre) { onDestino(DestinoMenu.CHAT) } }

            item(span = { GridItemSpan(2) }) { Titulo("Accesos rápidos") }
            item {
                AccesoRapido(DestinoMenu.BIBLIOTECA, "Contenido por materia, sin conexión.") { onDestino(DestinoMenu.BIBLIOTECA) }
            }
            item {
                // Cada rol ve su acceso: historial (estudiante), panel (docente) o cuentas (administrador).
                val (destino, detalle) = when {
                    esEstudiante -> DestinoMenu.MIS_CONSULTAS to "Tu historial de preguntas."
                    esAdmin -> DestinoMenu.CUENTAS to "Usuarios y contraseñas de los docentes."
                    else -> DestinoMenu.PANEL_DOCENTE to "Lo que preguntó tu grupo."
                }
                AccesoRapido(destino, detalle) { onDestino(destino) }
            }

            item(span = { GridItemSpan(2) }) { Titulo("Preguntas para empezar") }
            item(span = { GridItemSpan(2) }) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    preguntasSugeridas.forEach { pregunta ->
                        AssistChip(onClick = { onPregunta(pregunta) }, label = { Text(pregunta) })
                    }
                }
            }

            // Gestión del aula: solo docentes y administrador (el servidor tampoco deja a un estudiante).
            if (!esEstudiante) {
                item(span = { GridItemSpan(2) }) { Titulo("Gestión del aula") }
                items(modulos, key = { it.ruta }, span = { modulo ->
                    GridItemSpan(if (modulo.ruta == "consultas") 2 else 1)
                }) { modulo ->
                    if (modulo.ruta == "consultas") {
                        TarjetaConsultas(modulo) { onModulo(modulo) }
                    } else {
                        TarjetaModulo(modulo) { onModulo(modulo) }
                    }
                }
            }
        }
    }
}

@Composable
private fun Titulo(texto: String) {
    Text(texto, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 4.dp))
}

/** Acceso rápido a una sección del aula. */
@Composable
private fun AccesoRapido(destino: DestinoMenu, detalle: String, onClick: () -> Unit) {
    TarjetaAula(onClick = onClick) {
        Icon(destino.icono, contentDescription = null, tint = Naranja)
        Text(destino.texto, fontWeight = FontWeight.Bold)
        Text(detalle, style = MaterialTheme.typography.bodySmall, minLines = 2)
    }
}

/** Saludo con el logo de Anna IA y el nombre de quien entró en círculo sobre un degradado claro (contrasta con la barra naranja). */
@Composable
private fun SaludoAnna(nombre: String, onPreguntar: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(listOf(NaranjaClaro, Color(0xFFFFF7EE))))
            .padding(18.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.anna_logo),
            contentDescription = "Logo de Anna IA",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(84.dp)
                .clip(CircleShape)
                .border(3.dp, Naranja, CircleShape)
        )
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("¡Hola, ${nombre.substringBefore(' ')}!", color = Naranja, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(
                "Soy Anna IA. Te acompaño a aprender matemáticas, ciencias, español e historia, sin necesitar internet.",
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.bodyMedium
            )
            Button(onClick = onPreguntar) { Text("Preguntar a Anna") }
        }
    }
}

/** Tarjeta de un módulo: ilustración arriba (recortada con Crop) y el ícono, título y descripción abajo. */
@Composable
private fun TarjetaModulo(modulo: InfoModulo, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Image(
            painter = painterResource(id = modulo.imagen),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(4f / 3f)
        )
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Icon(modulo.icono, contentDescription = null, tint = Naranja, modifier = Modifier.size(20.dp))
                Text(modulo.titulo, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
            }
            Text(
                modulo.descripcion,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                minLines = 2,   // misma altura en todas las tarjetas
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/** Tarjeta destacada de Consultas a Anna: la cara de Anna y un fondo verde claro. */
@Composable
private fun TarjetaConsultas(modulo: InfoModulo, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = NaranjaClaro),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box {
                Image(
                    painter = painterResource(id = modulo.imagen),
                    contentDescription = "Anna IA",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .border(3.dp, Verde, CircleShape)
                )
                // Puntico verde de "en línea": Anna está disponible en la red de la escuela
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(16.dp)
                        .clip(CircleShape)
                        .background(Verde)
                        .border(2.dp, Color.White, CircleShape)
                )
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(modulo.icono, contentDescription = null, tint = Verde, modifier = Modifier.size(20.dp))
                    Text(modulo.titulo, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                }
                Text(modulo.descripcion, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
