package co.edu.ub.annaaula.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.ui.components.BarraSuperior
import co.edu.ub.annaaula.ui.components.TarjetaAula

/** Preguntas frecuentes sobre cómo funciona Anna IA en la escuela. */
private val ayuda = listOf(
    "¿Anna IA funciona sin internet?" to "Sí. El modelo y la biblioteca están en el servidor de la escuela.",
    "¿Cómo me conecto a Anna IA?" to "Conéctate al Wi-Fi del aula que te indique tu docente.",
    "¿Qué temas puede responder Anna?" to "Matemáticas, ciencias, español, historia, geografía y cultura wayúu, entre otros temas de la biblioteca.",
    "¿Dónde quedan mis preguntas?" to "Cada pregunta se guarda en el servidor como una consulta. Las ves en \"Mis consultas\" y tu docente en su panel.",
    "¿Tiene algún costo usar Anna IA?" to "Al funcionar en la red del aula, no consume datos móviles."
)

@Composable
fun AyudaScreen(onBack: () -> Unit) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { BarraSuperior("Ayuda", onBack, subtitulo = "Preguntas frecuentes y soporte") }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ayuda.forEach { (titulo, contenido) ->
                // Cada pregunta se abre y se cierra al tocarla.
                var abierta by rememberSaveable { mutableStateOf(false) }
                TarjetaAula(onClick = { abierta = !abierta }) {
                    Text(titulo, fontWeight = FontWeight.Bold)
                    if (abierta) Text(contenido)
                }
            }
        }
    }
}
