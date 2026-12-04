package co.edu.ub.annaaula.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Key
import androidx.compose.material.icons.outlined.ManageAccounts
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.R
import co.edu.ub.annaaula.ui.theme.BordeArena
import co.edu.ub.annaaula.ui.theme.Tinta

/** Franja con el tejido wayúu (diseño de Ronaldo), para adornar tarjetas y encabezados. */
@Composable
fun Tejido(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = R.drawable.tejido),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = modifier.fillMaxWidth().height(8.dp)
    )
}

/** Tarjeta blanca con borde de arena y el tejido arriba. */
@Composable
fun TarjetaAula(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    contenido: @Composable ColumnScope.() -> Unit
) {
    val forma = RoundedCornerShape(16.dp)
    val borde = BorderStroke(1.dp, BordeArena)
    val cuerpo: @Composable () -> Unit = {
        Column {
            Tejido()
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp), content = contenido)
        }
    }
    if (onClick != null) {
        Surface(onClick = onClick, modifier = modifier.fillMaxWidth(), shape = forma, color = Color.White,
            contentColor = Tinta, border = borde, shadowElevation = 2.dp, content = cuerpo)
    } else {
        Surface(modifier = modifier.fillMaxWidth(), shape = forma, color = Color.White,
            contentColor = Tinta, border = borde, shadowElevation = 2.dp, content = cuerpo)
    }
}

/** Destinos del menú de la barra superior. */
enum class DestinoMenu(val texto: String, val icono: ImageVector) {
    CHAT("Preguntar a Anna", Icons.Outlined.AutoAwesome),
    BIBLIOTECA("Biblioteca", Icons.AutoMirrored.Outlined.MenuBook),
    MIS_TAREAS("Mis tareas", Icons.Outlined.History),
    MIS_CONSULTAS("Mis consultas", Icons.Outlined.History),
    PANEL_DOCENTE("Panel docente", Icons.Outlined.Dashboard),
    CUENTAS("Cuentas de docentes", Icons.Outlined.ManageAccounts),
    CAMBIAR_CLAVE("Cambiar contraseña", Icons.Outlined.Key),
    CONFIGURACION("Configuración", Icons.Outlined.Settings),
    AYUDA("Ayuda", Icons.Outlined.HelpOutline),
    SALIR("Salir", Icons.AutoMirrored.Outlined.Logout)
}

/**
 * Menú (☰) de la barra superior, según el rol:
 * estudiante -> Mis consultas · docente -> Panel docente y Cambiar contraseña ·
 * administrador -> Cuentas de docentes y Cambiar contraseña.
 */
@Composable
fun MenuAnna(esEstudiante: Boolean, esAdmin: Boolean, onDestino: (DestinoMenu) -> Unit) {
    var abierto by remember { mutableStateOf(false) }
    val destinos = DestinoMenu.entries.filter {
        when (it) {
            DestinoMenu.MIS_TAREAS, DestinoMenu.MIS_CONSULTAS -> esEstudiante
            DestinoMenu.PANEL_DOCENTE -> !esEstudiante
            DestinoMenu.CUENTAS -> esAdmin
            DestinoMenu.CAMBIAR_CLAVE -> !esEstudiante
            else -> true
        }
    }
    Box {
        IconButton(onClick = { abierto = true }) {
            Icon(Icons.Filled.Menu, contentDescription = "Menú", tint = Color.White)
        }
        DropdownMenu(expanded = abierto, onDismissRequest = { abierto = false }) {
            destinos.forEach { destino ->
                DropdownMenuItem(
                    text = { Text(destino.texto) },
                    leadingIcon = { Icon(destino.icono, contentDescription = null) },
                    onClick = {
                        abierto = false
                        onDestino(destino)
                    }
                )
            }
        }
    }
}

/**
 * Campo de contraseña: se ve con puntos y tiene un ojo para mostrarla.
 * KeyboardType.Password evita que el teclado la guarde o la sugiera.
 */
@Composable
fun CampoClave(valor: String, onCambio: (String) -> Unit, etiqueta: String, modifier: Modifier = Modifier) {
    var visible by remember { mutableStateOf(false) }
    OutlinedTextField(
        value = valor,
        onValueChange = onCambio,
        label = { Text(etiqueta) },
        singleLine = true,
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, autoCorrectEnabled = false),
        trailingIcon = {
            IconButton(onClick = { visible = !visible }) {
                Icon(
                    if (visible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                    contentDescription = if (visible) "Ocultar contraseña" else "Mostrar contraseña"
                )
            }
        },
        modifier = modifier.fillMaxWidth()
    )
}
