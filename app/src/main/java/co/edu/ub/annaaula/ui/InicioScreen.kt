package co.edu.ub.annaaula.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.unit.sp
import co.edu.ub.annaaula.ui.theme.*
import co.edu.ub.annaaula.R
import co.edu.ub.annaaula.core.ui.InfoModulo

private val accesos = listOf("Anna IA", "Biblioteca", "Mis consultas")
internal val preguntas = listOf("¿Qué es la energía solar?", "Explícame el ciclo del agua", "Háblame sobre la cultura wayúu", "Ayúdame con las fracciones", "¿Qué es un ecosistema?", "¿Cómo funciona un panel solar?")

@Composable
internal fun Tarjeta(contenido: @Composable ColumnScope.() -> Unit) {
    Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp), color = Color.White,
        contentColor = Tinta, border = BorderStroke(1.dp, BordeArena), shadowElevation = 2.dp) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp), content = contenido)
    }
}

@Composable
internal fun Titulo(texto: String) = Text(texto, fontSize = 21.sp, fontWeight = FontWeight.Bold)

@Composable
internal fun Retrato(imagen: Int, lado: Int) {
    Image(painterResource(imagen), "Anna IA", Modifier.size(lado.dp).clip(CircleShape).background(Color.White),
        contentScale = ContentScale.Crop, alignment = Alignment.TopCenter)
}

@Composable
fun InicioScreen(modulos: List<InfoModulo>, onModulo: (InfoModulo) -> Unit) {
    var pagina by rememberSaveable { mutableStateOf("Ingreso") }
    var nombre by rememberSaveable { mutableStateOf("") }
    var rol by rememberSaveable { mutableStateOf("Estudiante") }
    var pregunta by rememberSaveable { mutableStateOf("") }
    var menu by remember { mutableStateOf(false) }
    val paginas = listOf("Inicio") + accesos + listOfNotNull("Panel docente".takeIf { rol == "Docente" }, "Configuración", "Ayuda", "Gestión del aula")
    BackHandler(pagina !in listOf("Ingreso", "Inicio")) { pagina = "Inicio" }
    Surface(color = Arena, contentColor = Tinta) {
        Column(Modifier.fillMaxSize().safeDrawingPadding().imePadding()) {
            if (pagina != "Ingreso") {
                Row(Modifier.fillMaxWidth().background(Color.White).padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Box {
                        TextButton(onClick = { menu = true }) { Text("☰  Menú") }
                        DropdownMenu(menu, { menu = false }) {
                            (paginas + "Salir").forEach { destino ->
                                DropdownMenuItem(text = { Text(destino) }, onClick = {
                                    menu = false
                                    if (destino == "Salir") {
                                        nombre = ""
                                        pregunta = ""
                                        rol = "Estudiante"
                                        pagina = "Ingreso"
                                    } else pagina = destino
                                })
                            }
                        }
                    }
                    Text(pagina, Modifier.weight(1f), fontWeight = FontWeight.Bold)
                    Text(nombre.trim(), modifier = Modifier.widthIn(max = 90.dp).padding(end = 6.dp), maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis, fontSize = 13.sp)
                    Retrato(R.drawable.anna_avatar, 34)
                }
                Image(painterResource(R.drawable.tejido), null, Modifier.fillMaxWidth().height(8.dp), contentScale = ContentScale.Crop)
            }
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                if (pagina in listOf("Ingreso", "Inicio", "Anna IA")) {
                    Image(painterResource(R.drawable.inicio_fondo), null, Modifier.matchParentSize(),
                        contentScale = ContentScale.Crop, alpha = .18f)
                }
                key(pagina) {
                    Column(Modifier.widthIn(max = 650.dp).fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp, if (pagina == "Ingreso") Alignment.CenterVertically else Alignment.Top),
                        horizontalAlignment = Alignment.CenterHorizontally) {
                        when (pagina) {
                            "Ingreso" -> Tarjeta {
                                Box(Modifier.align(Alignment.CenterHorizontally)) { Retrato(R.drawable.anna, 78) }
                                Titulo("¡Hola! Soy Anna IA")
                                Text("Tu asistente educativo. Funciona en la red del aula, sin internet.")
                                OutlinedTextField(nombre, { nombre = it.take(60) }, Modifier.fillMaxWidth(), singleLine = true, label = { Text("¿Cómo te llamas?") })
                                Text("Ingreso como", fontWeight = FontWeight.Bold)
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf("Estudiante", "Docente").forEach {
                                        FilterChip(
                                            selected = rol == it,
                                            onClick = { rol = it },
                                            label = { Text(it) },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = NaranjaClaro,
                                                selectedLabelColor = TextoNaranja
                                            )
                                        )
                                    }
                                }
                                Button({ pagina = "Inicio" }, Modifier.fillMaxWidth(), enabled = nombre.trim().length >= 3) { Text("Entrar") }
                            }
                            "Inicio" -> {
                                Image(painterResource(R.drawable.anna), "Anna IA", Modifier.size(142.dp))
                                Text("ANNA IA", color = Naranja, fontSize = 34.sp, fontWeight = FontWeight.Black)
                                Text("ASISTENTE DE APRENDIZAJE OFFLINE", color = Turquesa, letterSpacing = 1.sp, fontSize = 12.sp)
                                Tarjeta {
                                    Retrato(R.drawable.anna_avatar, 68)
                                    Titulo("¡Hola! Bienvenido de nuevo, ${nombre.trim()}")
                                    Text("Anna IA te acompaña a aprender matemáticas, ciencias, español, historia y cultura wayúu, sin necesitar conexión a internet.")
                                    Button({ pagina = "Anna IA" }) { Text("Preguntar a Anna") }
                                }
                                Titulo("Accesos rápidos")
                                val titulos = listOf("Preguntar a Anna IA", "Explorar Biblioteca", "Ver mis consultas")
                                val detalles = listOf("Resuelve tus dudas con inteligencia artificial offline.", "Wikipedia offline y contenido por materia.", "Revisa el historial de tus preguntas.")
                                accesos.forEachIndexed { indice, destino ->
                                    Box(Modifier.clickable { pagina = destino }) {
                                        Tarjeta { Titulo(titulos[indice]); Text(detalles[indice]) }
                                    }
                                }
                                Titulo("Preguntas frecuentes para empezar")
                                preguntas.forEach { sugerencia ->
                                    Button(
                                        onClick = {
                                            pregunta = sugerencia
                                            pagina = "Anna IA"
                                        },
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Naranja,
                                            contentColor = Color.White
                                        )
                                    ) { Text(sugerencia) }
                                }
                            }
                            "Biblioteca" -> Biblioteca { pregunta = it; pagina = "Anna IA" }
                            "Anna IA" -> ChatAnna(pregunta) { pregunta = it }
                            "Gestión del aula" -> modulos.forEach { modulo ->
                                Box(Modifier.clickable { onModulo(modulo) }) { Tarjeta { Titulo(modulo.titulo); Text(modulo.descripcion) } }
                            }
                            else -> SeccionAula(pagina)
                        }
                    }
                }
            }
        }
    }
}
