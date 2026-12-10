package co.edu.ub.annaaula.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.R
import co.edu.ub.annaaula.ui.state.Rol
import co.edu.ub.annaaula.ui.state.SesionUiState
import co.edu.ub.annaaula.ui.components.CampoClave
import co.edu.ub.annaaula.ui.components.Cargando
import co.edu.ub.annaaula.ui.components.MensajeError
import co.edu.ub.annaaula.ui.components.Selector
import co.edu.ub.annaaula.ui.components.TarjetaAula
import co.edu.ub.annaaula.ui.theme.Arena
import co.edu.ub.annaaula.ui.theme.NaranjaClaro
import co.edu.ub.annaaula.ui.theme.TextoNaranja

/**
 * Ingreso (diseño de Ronaldo):
 * - Estudiante: elige su nombre de la lista del servidor. Sin contraseña, porque solo puede
 *   preguntarle a Anna y ver lo suyo (el servidor no le deja hacer nada más).
 * - Docente o administrador: usuario y contraseña, verificados en el servidor.
 */
@Composable
fun IngresoScreen(
    uiState: SesionUiState,
    onRol: (Rol) -> Unit,
    onEstudiante: (Int) -> Unit,
    onUsuario: (String) -> Unit,
    onClave: (String) -> Unit,
    onReintentar: () -> Unit,
    onEntrar: () -> Unit
) {
    Box(Modifier.fillMaxSize().background(Arena), contentAlignment = Alignment.Center) {
        // Fondo con la ilustración de inicio, muy suave para que el texto se lea bien.
        Image(
            painter = painterResource(id = R.drawable.inicio_fondo),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = 0.18f,
            modifier = Modifier.matchParentSize()
        )
        Column(
            modifier = Modifier
                .widthIn(max = 520.dp)
                .safeDrawingPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TarjetaAula {
                Image(
                    painter = painterResource(id = R.drawable.anna),
                    contentDescription = "Anna IA",
                    contentScale = ContentScale.Crop,
                    alignment = Alignment.TopCenter,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .size(96.dp)
                        .clip(CircleShape)
                )
                Text(
                    "¡Hola! Soy Anna IA",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    "Tu asistente educativo. Funciona en la red del aula, sin internet.",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                Text("Ingreso como", fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Rol.entries.forEach { rol ->
                        FilterChip(
                            selected = uiState.rol == rol,
                            onClick = { onRol(rol) },
                            label = { Text(rol.texto) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = NaranjaClaro,
                                selectedLabelColor = TextoNaranja
                            )
                        )
                    }
                }

                when (uiState.rol) {
                    // Lista pública: solo id, nombre y grupo (GET /api/v1/auth/estudiantes).
                    Rol.ESTUDIANTE -> when {
                        uiState.cargando -> Cargando("Buscando en el servidor...")
                        uiState.estudiantes.isEmpty() && uiState.error != null -> MensajeError(uiState.error, onReintentar)
                        else -> Selector(
                            etiqueta = "¿Quién eres?",
                            textoSeleccionado = uiState.nombreElegido,
                            opciones = uiState.estudiantes.map { it.id.toString() to it.nombre },
                            onElegir = { onEstudiante(it.toInt()) },
                            vacio = "No hay estudiantes registrados"
                        )
                    }
                    // Usuario y contraseña (POST /api/v1/auth/login).
                    Rol.DOCENTE -> {
                        OutlinedTextField(
                            value = uiState.usuario,
                            onValueChange = onUsuario,
                            label = { Text("Usuario") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(autoCorrectEnabled = false),
                            modifier = Modifier.fillMaxWidth()
                        )
                        CampoClave(valor = uiState.clave, onCambio = onClave, etiqueta = "Contraseña")
                    }
                }

                // Errores del servidor: "Usuario o contraseña incorrectos", "Demasiados intentos"...
                if (uiState.error != null && !(uiState.rol == Rol.ESTUDIANTE && uiState.estudiantes.isEmpty())) {
                    MensajeError(uiState.error)
                }

                Button(
                    onClick = onEntrar,
                    enabled = !uiState.ingresando,
                    modifier = Modifier.fillMaxWidth()
                ) { Text(if (uiState.ingresando) "Entrando..." else "Entrar") }
            }

            // Sin internet no hay correo de recuperación: la contraseña la restablece el administrador.
            Text(
                text = if (uiState.rol == Rol.ESTUDIANTE) "¿No apareces? Pídele a tu docente que te registre."
                else "¿Olvidaste tu contraseña? Pídele al administrador de la escuela que la restablezca.",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 12.dp)
            )
        }
    }
}
