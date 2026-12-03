package co.edu.ub.annaaula.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.ui.theme.*
import co.edu.ub.annaaula.R

private data class Materia(val nombre: String, val descripcion: String, val icono: String, val imagen: Int, val color: Color)

private val materias = listOf(
    Materia("Matemáticas", "Números, fracciones y geometría", "🔢", R.drawable.matematicas, Matematicas),
    Materia("Ciencias Naturales", "Seres vivos, agua y energía", "🌿", R.drawable.ciencias, Ciencias),
    Materia("Español y Literatura", "Lectura, escritura y gramática", "📕", R.drawable.literatura, Literatura),
    Materia("Cultura Wayúu", "Historia, lengua y tradiciones", "☀️", R.drawable.wayuu, CulturaWayuu),
    Materia("Historia", "Colombia y el mundo", "⏳", R.drawable.historia, Historia),
    Materia("Geografía", "Mapas, climas y regiones", "🌍", R.drawable.geografia, Geografia)
)

@Composable
internal fun Biblioteca(abrir: (String) -> Unit) {
    var filtro by rememberSaveable { mutableStateOf("") }
    Titulo("¡Elige una materia!")
    Text("Contenido educativo disponible sin conexión para divertirnos y aprender con Anna IA.")
    OutlinedTextField(filtro, { filtro = it }, Modifier.fillMaxWidth(), label = { Text("Buscar una materia en la biblioteca…") }, singleLine = true)
    val resultados = materias.filter { it.nombre.contains(filtro.trim(), ignoreCase = true) }
    if (resultados.isEmpty()) Text("No hay materias que coincidan con tu búsqueda.")
    resultados.forEach { materia ->
        Column(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp))
                .background(Color.White)
                .border(1.dp, BordeArena, RoundedCornerShape(16.dp))
                .clickable { abrir("Quiero aprender sobre ${materia.nombre}") }
        ) {
            Image(painterResource(R.drawable.tejido), null,
                Modifier.fillMaxWidth().height(8.dp), contentScale = ContentScale.Crop)
            Row(
                Modifier.fillMaxWidth().heightIn(min = 155.dp).padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(Modifier.weight(1.2f), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    Text(materia.icono, Modifier.background(materia.color.copy(alpha = .10f),
                        RoundedCornerShape(8.dp)).padding(5.dp))
                    Text(materia.nombre, color = materia.color, style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold)
                    Text(materia.descripcion, color = Tinta, style = MaterialTheme.typography.bodyMedium)
                    Text("● Disponible offline", color = Verde, style = MaterialTheme.typography.labelSmall)
                }
                Image(painterResource(materia.imagen), null, Modifier.weight(1f).aspectRatio(4f / 3f),
                    contentScale = ContentScale.Fit)
            }
        }
    }
}

@Composable
internal fun ChatAnna(pregunta: String, escribir: (String) -> Unit) {
    Tarjeta {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Retrato(R.drawable.anna_avatar, 38)
            Text("Anna IA", Modifier.weight(1f), fontWeight = FontWeight.Bold)
            TextButton({ escribir("") }, enabled = pregunta.isNotEmpty()) { Text("Nueva consulta") }
        }
        HorizontalDivider()
        Column(Modifier.fillMaxWidth().padding(vertical = 18.dp), horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Retrato(R.drawable.anna_avatar, 100)
            Titulo("¡Hola!")
            Text("Soy Anna IA, tu asistente educativo.", fontWeight = FontWeight.Bold)
            Text("Puedo ayudarte en matemáticas, ciencias, español, historia, cultura wayúu y muchas otras áreas, sin conexión a internet.")
            preguntas.take(3).forEach { AssistChip({ escribir(it) }, { Text(it) }) }
        }
        OutlinedTextField(pregunta, escribir, Modifier.fillMaxWidth(), label = { Text("Escribe tu pregunta…") })
        Button({}, enabled = false, modifier = Modifier.align(Alignment.End)) { Text("Enviar") }
    }
}

private val ayuda = listOf(
    "¿Anna IA funciona sin internet?" to "Sí. El modelo y la biblioteca están en el servidor de la escuela.",
    "¿Cómo me conecto a Anna IA?" to "Conéctate al Wi-Fi del aula que te indique tu docente.",
    "¿Qué temas puede responder Anna?" to "Matemáticas, ciencias, español, historia, geografía y cultura wayúu, entre otros temas de la biblioteca.",
    "¿Tiene algún costo usar Anna IA?" to "Al funcionar en la red del aula, no consume datos móviles."
)

@Composable
internal fun SeccionAula(pagina: String) {
    when (pagina) {
        "Mis consultas" -> {
            Text("Historial de preguntas realizadas a Anna IA.")
            Tarjeta { Text("Aún no has hecho consultas. Empieza en Anna IA.") }
        }
        "Panel docente" -> {
            Text("Qué preguntó tu grupo y qué temas no encontró la biblioteca.")
            listOf("Consultas del grupo", "Estudiantes activos", "Sin respuesta en la biblioteca").forEach {
                Tarjeta { Titulo("0"); Text(it) }
            }
            Titulo("Consultas")
            var filtrar by rememberSaveable { mutableStateOf(false) }
            FilterChip(filtrar, { filtrar = !filtrar }, { Text("Solo sin respuesta") })
            Tarjeta { Text("No hay consultas para mostrar.") }
            Titulo("Temas más consultados")
        }
        "Configuración" -> {
            Text("Personaliza tu experiencia con Anna IA.")
            Tarjeta { Titulo("Servidor local"); Text("Sin conexión") }
            var escala by rememberSaveable { mutableFloatStateOf(100f) }
            Tarjeta { Titulo("Tamaño de texto"); Text("${escala.toInt()} %"); Slider(escala, { escala = it }, valueRange = 90f..130f, steps = 3) }
            var avisos by rememberSaveable { mutableStateOf(true) }
            Tarjeta { Titulo("Notificaciones"); Text("Avisos de nuevo contenido offline"); Switch(avisos, { avisos = it }) }
        }
        "Ayuda" -> {
            Text("Preguntas frecuentes y soporte.")
            ayuda.forEach { (titulo, contenido) ->
                var abierta by rememberSaveable { mutableStateOf(false) }
                Box(Modifier.clickable { abierta = !abierta }) {
                    Tarjeta { Text(titulo, fontWeight = FontWeight.Bold); if (abierta) Text(contenido) }
                }
            }
        }
    }
}
