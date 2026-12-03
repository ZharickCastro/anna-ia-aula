package co.edu.ub.annaaula.navigation

import androidx.annotation.DrawableRes
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import co.edu.ub.annaaula.ui.screens.DetalleScreen
import co.edu.ub.annaaula.ui.screens.FormularioScreen
import co.edu.ub.annaaula.ui.screens.ListaScreen
import co.edu.ub.annaaula.ui.viewModel.CrudViewModel

/** Datos de un módulo para el menú y la navegación. */
data class InfoModulo(
    val ruta: String,          // "estudiantes" (igual que en la API: /api/v1/estudiantes)
    val titulo: String,        // "Estudiantes"
    val singular: String,      // "estudiante"
    val descripcion: String,
    @DrawableRes val imagen: Int,  // ilustración de res/drawable-nodpi (encabezado y tarjeta del menú)
    val icono: ImageVector,        // ícono de Material para la tarjeta y los avatares de la lista
    val femenino: Boolean = false
) {
    val nuevo get() = if (femenino) "Nueva" else "Nuevo"   // texto del botón: "Nueva escuela"
}

object Rutas {
    fun lista(modulo: String) = modulo
    fun detalle(modulo: String, id: Int) = "$modulo/detalle/$id"
    fun formulario(modulo: String, id: Int? = null) = "$modulo/formulario?id=${id ?: -1}"
}

/**
 * Las 3 pantallas de un módulo (lista, detalle y formulario) en un grafo anidado:
 * comparten el mismo ViewModel del módulo, como en CampusApp.
 */
inline fun <reified VM : CrudViewModel<*>> NavGraphBuilder.moduloCrud(
    navController: NavController,
    info: InfoModulo
) {
    val grafo = "${info.ruta}_grafo"
    navigation(route = grafo, startDestination = Rutas.lista(info.ruta)) {

        composable(route = Rutas.lista(info.ruta)) { entry ->
            val graphEntry = remember(entry) { navController.getBackStackEntry(grafo) }
            val viewModel: VM = hiltViewModel(graphEntry)
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            LaunchedEffect(Unit) { viewModel.cargarLista() }

            ListaScreen(
                info = info,
                uiState = uiState,
                onBusqueda = viewModel::cambiarBusqueda,
                onRetry = viewModel::cargarLista,
                onItemClick = { id -> navController.navigate(Rutas.detalle(info.ruta, id)) },
                onNuevo = { navController.navigate(Rutas.formulario(info.ruta)) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "${info.ruta}/detalle/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entry ->
            val graphEntry = remember(entry) { navController.getBackStackEntry(grafo) }
            val viewModel: VM = hiltViewModel(graphEntry)
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val id = entry.arguments?.getInt("id") ?: 0
            LaunchedEffect(id) { viewModel.cargarDetalle(id) }

            DetalleScreen(
                info = info,
                uiState = uiState,
                onRetry = { viewModel.cargarDetalle(id) },
                onEditar = { navController.navigate(Rutas.formulario(info.ruta, id)) },
                onEliminar = { viewModel.eliminar(id) { navController.popBackStack() } },
                onRelacionadoClick = { modulo, otroId -> navController.navigate(Rutas.detalle(modulo, otroId)) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "${info.ruta}/formulario?id={id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType; defaultValue = -1 })
        ) { entry ->
            val graphEntry = remember(entry) { navController.getBackStackEntry(grafo) }
            val viewModel: VM = hiltViewModel(graphEntry)
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val id = (entry.arguments?.getInt("id") ?: -1).takeIf { it > 0 }
            LaunchedEffect(id) { viewModel.prepararFormulario(id) }

            FormularioScreen(
                info = info,
                titulo = if (id == null) "${info.nuevo} ${info.singular}" else "Editar ${info.singular}",
                campos = viewModel.campos,
                uiState = uiState,
                textoGuardando = viewModel.textoGuardando,
                onCambio = viewModel::cambiarValor,
                onGuardar = {
                    viewModel.guardar { guardadoId ->
                        // Se quita el formulario para que "atrás" no vuelva a él.
                        navController.popBackStack()
                        if (id == null) navController.navigate(Rutas.detalle(info.ruta, guardadoId))
                        else viewModel.cargarDetalle(guardadoId)
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
