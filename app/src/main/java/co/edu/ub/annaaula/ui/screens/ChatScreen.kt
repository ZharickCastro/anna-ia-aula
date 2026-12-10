package co.edu.ub.annaaula.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.AssistChip
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.R
import co.edu.ub.annaaula.ui.state.ChatUiState
import co.edu.ub.annaaula.ui.components.BarraSuperior
import co.edu.ub.annaaula.ui.components.BurbujaAnna
import co.edu.ub.annaaula.ui.components.Cargando
import co.edu.ub.annaaula.ui.components.MensajeError
import co.edu.ub.annaaula.ui.components.Selector
import co.edu.ub.annaaula.ui.theme.Naranja

/** Preguntas para empezar (las mismas del inicio). */
val preguntasSugeridas = listOf(
    "¿Qué es la energía solar?",
    "Explícame el ciclo del agua",
    "Háblame sobre la cultura wayúu",
    "Ayúdame con las fracciones",
    "¿Qué es un ecosistema?",
    "¿Cómo funciona un panel solar?"
)

/**
 * Chat con Anna IA. Cada pregunta crea una consulta real en el servidor y la respuesta de Anna
 * aparece como burbuja, con las fuentes de la biblioteca que usó.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ChatScreen(
    uiState: ChatUiState,
    esDocente: Boolean,
    onEscribir: (String) -> Unit,
    onEstudiante: (Int) -> Unit,
    onEnviar: () -> Unit,
    onNueva: () -> Unit,
    onBack: () -> Unit
) {
    val lista = rememberLazyListState()
    // Cada vez que llega una respuesta, baja hasta el final de la conversación.
    LaunchedEffect(uiState.conversacion.size, uiState.enviando) {
        val total = lista.layoutInfo.totalItemsCount
        if (total > 0) lista.animateScrollToItem(total - 1)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize().imePadding(),
        topBar = {
            BarraSuperior(
                titulo = "Anna IA",
                onBack = onBack,
                subtitulo = "Responde con la biblioteca de la escuela",
                acciones = {
                    TextButton(onClick = onNueva, enabled = uiState.conversacion.isNotEmpty()) {
                        Text("Nueva", color = Color.White)
                    }
                }
            )
        },
        bottomBar = {
            // Caja para escribir la pregunta y botón de enviar.
            Surface(shadowElevation = 8.dp) {
                Row(
                    modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = uiState.pregunta,
                        onValueChange = onEscribir,
                        label = { Text("Escribe tu pregunta…") },
                        enabled = !uiState.enviando,
                        maxLines = 4,
                        modifier = Modifier.weight(1f)
                    )
                    FilledIconButton(onClick = onEnviar, enabled = !uiState.enviando && uiState.pregunta.isNotBlank()) {
                        Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Enviar")
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            state = lista,
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // El docente pregunta a nombre de un estudiante (la consulta necesita estudianteId).
            if (esDocente) item {
                Selector(
                    etiqueta = "Preguntar a nombre de",
                    textoSeleccionado = uiState.estudiantes.find { it.id == uiState.estudianteId }?.nombre.orEmpty(),
                    opciones = uiState.estudiantes.map { it.id.toString() to it.nombre },
                    onElegir = { onEstudiante(it.toInt()) },
                    vacio = "No hay estudiantes registrados"
                )
            }

            if (uiState.conversacion.isEmpty() && !uiState.enviando) item {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.anna_avatar),
                        contentDescription = "Anna IA",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.size(100.dp).clip(CircleShape)
                    )
                    Text("¡Hola!", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text("Soy Anna IA, tu asistente educativo.", fontWeight = FontWeight.Bold)
                    Text(
                        "Puedo ayudarte en matemáticas, ciencias, español, historia, cultura wayúu y otras áreas, sin conexión a internet.",
                        textAlign = TextAlign.Center
                    )
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)) {
                        preguntasSugeridas.take(3).forEach { sugerencia ->
                            AssistChip(onClick = { onEscribir(sugerencia) }, label = { Text(sugerencia) })
                        }
                    }
                }
            }

            // La conversación: pregunta (derecha, naranja) y respuesta de Anna (burbuja verde).
            items(uiState.conversacion, key = { it.id }) { consulta ->
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    BurbujaPregunta(consulta.pregunta)
                    BurbujaAnna(consulta.respuesta.orEmpty())
                    if (consulta.fuentes.isNotEmpty()) {
                        Text(
                            "Fuentes: " + consulta.fuentes.joinToString(", "),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.outline,
                            modifier = Modifier.padding(start = 54.dp)
                        )
                    }
                }
            }

            if (uiState.enviando) item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    BurbujaPregunta(uiState.pregunta)
                    Cargando("Anna está buscando en la biblioteca y escribiendo... puede tardar hasta un minuto.")
                }
            }

            uiState.error?.let { item { MensajeError(it) } }
        }
    }
}

/** Lo que preguntó la persona, alineado a la derecha. */
@Composable
private fun BurbujaPregunta(texto: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
        Surface(
            color = Naranja,
            contentColor = Color.White,
            shape = RoundedCornerShape(topStart = 18.dp, topEnd = 4.dp, bottomEnd = 18.dp, bottomStart = 18.dp),
            modifier = Modifier.padding(start = 48.dp)
        ) {
            Text(texto, modifier = Modifier.padding(14.dp))
        }
    }
}
