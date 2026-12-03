package co.edu.ub.annaaula.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import co.edu.ub.annaaula.ui.components.DestinoMenu
import co.edu.ub.annaaula.ui.screens.AyudaScreen
import co.edu.ub.annaaula.ui.screens.BibliotecaScreen
import co.edu.ub.annaaula.ui.screens.ChatScreen
import co.edu.ub.annaaula.ui.screens.ConfiguracionScreen
import co.edu.ub.annaaula.ui.screens.IngresoScreen
import co.edu.ub.annaaula.ui.screens.InicioScreen
import co.edu.ub.annaaula.ui.screens.MisConsultasScreen
import co.edu.ub.annaaula.ui.screens.PanelDocenteScreen
import co.edu.ub.annaaula.ui.viewModel.BibliotecaViewModel
import co.edu.ub.annaaula.ui.viewModel.ChatViewModel
import co.edu.ub.annaaula.ui.viewModel.ConfiguracionViewModel
import co.edu.ub.annaaula.ui.viewModel.ConsultasViewModel
import co.edu.ub.annaaula.ui.viewModel.DocentesViewModel
import co.edu.ub.annaaula.ui.viewModel.EscuelasViewModel
import co.edu.ub.annaaula.ui.viewModel.EstudiantesViewModel
import co.edu.ub.annaaula.ui.viewModel.GruposViewModel
import co.edu.ub.annaaula.ui.viewModel.MateriasViewModel
import co.edu.ub.annaaula.ui.viewModel.MisConsultasViewModel
import co.edu.ub.annaaula.ui.viewModel.PanelDocenteViewModel
import co.edu.ub.annaaula.ui.viewModel.SesionViewModel
import co.edu.ub.annaaula.ui.viewModel.TareasViewModel

/**
 * Mapa de pantallas de la app.
 *   ingreso -> inicio -> chat, biblioteca, mis consultas, panel docente, configuración, ayuda
 *                     -> los 7 módulos (lista, detalle y formulario, ver NavegacionModulo.kt)
 * La sesión (SesionViewModel) se pide AQUÍ, fuera del NavHost: así es una sola para toda la app.
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val sesionViewModel: SesionViewModel = hiltViewModel()
    val sesion by sesionViewModel.uiState.collectAsStateWithLifecycle()

    // Tamaño de letra elegido en Configuración: se aplica a TODAS las pantallas.
    val densidad = LocalDensity.current
    CompositionLocalProvider(LocalDensity provides Density(densidad.density, densidad.fontScale * sesion.escalaTexto)) {

        NavHost(navController = navController, startDestination = "ingreso") {

            composable("ingreso") {
                LaunchedEffect(Unit) { sesionViewModel.cargarPersonas() }
                IngresoScreen(
                    uiState = sesion,
                    onRol = sesionViewModel::elegirRol,
                    onPersona = sesionViewModel::elegirPersona,
                    onReintentar = sesionViewModel::cargarPersonas,
                    onEntrar = {
                        sesionViewModel.entrar()
                        // Se quita "ingreso" de la pila: "atrás" en el inicio cierra la app.
                        navController.navigate("inicio") { popUpTo("ingreso") { inclusive = true } }
                    },
                    // Si la persona no está registrada, se abre el módulo para registrarla.
                    onGestion = { navController.navigate(if (sesion.esDocente) "docentes_grafo" else "estudiantes_grafo") }
                )
            }

            composable("inicio") {
                InicioScreen(
                    nombre = sesion.nombre,
                    esDocente = sesion.esDocente,
                    modulos = Modulos.todos,
                    onModulo = { navController.navigate("${it.ruta}_grafo") },
                    onDestino = { destino -> irA(navController, destino) { sesionViewModel.salir() } },
                    onPregunta = { navController.navigate(rutaChat(it)) }
                )
            }

            composable(
                route = "chat?pregunta={pregunta}",
                arguments = listOf(navArgument("pregunta") { type = NavType.StringType; defaultValue = "" })
            ) { entry ->
                val viewModel: ChatViewModel = hiltViewModel()
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                val preguntaInicial = entry.arguments?.getString("pregunta").orEmpty()
                // El estudiante pregunta a su nombre; el docente elige el estudiante (null).
                LaunchedEffect(Unit) {
                    viewModel.iniciar(if (sesion.esDocente) null else sesion.personaId, preguntaInicial)
                }
                ChatScreen(
                    uiState = uiState,
                    esDocente = sesion.esDocente,
                    onEscribir = viewModel::escribir,
                    onEstudiante = viewModel::elegirEstudiante,
                    onEnviar = viewModel::enviar,
                    onNueva = viewModel::nuevaConversacion,
                    onBack = { navController.popBackStack() }
                )
            }

            composable("biblioteca") {
                val viewModel: BibliotecaViewModel = hiltViewModel()
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                BibliotecaScreen(
                    uiState = uiState,
                    onBuscar = viewModel::buscar,
                    onRetry = viewModel::cargar,
                    onMateria = { navController.navigate(rutaChat(it)) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable("mis_consultas") {
                val viewModel: MisConsultasViewModel = hiltViewModel()
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                val estudianteId = sesion.personaId ?: 0
                LaunchedEffect(Unit) { viewModel.cargar(estudianteId) }
                MisConsultasScreen(
                    uiState = uiState,
                    nombre = sesion.nombre,
                    onRetry = { viewModel.cargar(estudianteId) },
                    onConsulta = { navController.navigate(Rutas.detalle("consultas", it)) },
                    onPreguntar = { navController.navigate(rutaChat("")) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable("panel_docente") {
                val viewModel: PanelDocenteViewModel = hiltViewModel()
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                val docenteId = sesion.personaId ?: 0
                LaunchedEffect(Unit) { viewModel.cargar(docenteId) }
                PanelDocenteScreen(
                    uiState = uiState,
                    nombre = sesion.nombre,
                    onRetry = { viewModel.cargar(docenteId) },
                    onFiltro = viewModel::cambiarFiltro,
                    onConsulta = { navController.navigate(Rutas.detalle("consultas", it)) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable("configuracion") {
                val viewModel: ConfiguracionViewModel = hiltViewModel()
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                ConfiguracionScreen(
                    uiState = uiState,
                    escalaTexto = sesion.escalaTexto,
                    onEscala = sesionViewModel::cambiarEscala,
                    onComprobar = viewModel::comprobar,
                    onBack = { navController.popBackStack() }
                )
            }

            composable("ayuda") {
                AyudaScreen(onBack = { navController.popBackStack() })
            }

            // Cada módulo: lista -> detalle -> formulario (crear / editar), con su propio ViewModel.
            moduloCrud<EscuelasViewModel>(navController, Modulos.escuelas)
            moduloCrud<DocentesViewModel>(navController, Modulos.docentes)
            moduloCrud<GruposViewModel>(navController, Modulos.grupos)
            moduloCrud<EstudiantesViewModel>(navController, Modulos.estudiantes)
            moduloCrud<MateriasViewModel>(navController, Modulos.materias)
            moduloCrud<TareasViewModel>(navController, Modulos.tareas)
            moduloCrud<ConsultasViewModel>(navController, Modulos.consultas)
        }
    }
}

/** Ruta del chat con una pregunta ya escrita (Uri.encode porque lleva espacios y tildes). */
private fun rutaChat(pregunta: String) = "chat?pregunta=${Uri.encode(pregunta)}"

/** A dónde lleva cada opción del menú. Salir borra la sesión y vuelve al ingreso. */
private fun irA(navController: NavHostController, destino: DestinoMenu, onSalir: () -> Unit) {
    when (destino) {
        DestinoMenu.CHAT -> navController.navigate(rutaChat(""))
        DestinoMenu.BIBLIOTECA -> navController.navigate("biblioteca")
        DestinoMenu.MIS_CONSULTAS -> navController.navigate("mis_consultas")
        DestinoMenu.PANEL_DOCENTE -> navController.navigate("panel_docente")
        DestinoMenu.CONFIGURACION -> navController.navigate("configuracion")
        DestinoMenu.AYUDA -> navController.navigate("ayuda")
        DestinoMenu.SALIR -> {
            onSalir()
            navController.navigate("ingreso") { popUpTo(0) { inclusive = true } }
        }
    }
}
