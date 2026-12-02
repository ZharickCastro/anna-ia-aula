package co.edu.ub.annaaula.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import co.edu.ub.annaaula.ui.screens.InicioScreen
import co.edu.ub.annaaula.ui.viewModel.ConsultasViewModel
import co.edu.ub.annaaula.ui.viewModel.DocentesViewModel
import co.edu.ub.annaaula.ui.viewModel.EscuelasViewModel
import co.edu.ub.annaaula.ui.viewModel.EstudiantesViewModel
import co.edu.ub.annaaula.ui.viewModel.GruposViewModel
import co.edu.ub.annaaula.ui.viewModel.MateriasViewModel
import co.edu.ub.annaaula.ui.viewModel.TareasViewModel

/**
 * Mapa de pantallas de la app. Empieza en "inicio" (el menú con los 7 módulos) y desde ahí
 * cada módulo abre sus 3 pantallas: lista, detalle y formulario (ver NavegacionModulo.kt).
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "inicio") {
        composable("inicio") {
            InicioScreen(
                modulos = Modulos.todos,
                onModulo = { navController.navigate("${it.ruta}_grafo") }
            )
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
