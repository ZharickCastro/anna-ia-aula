package co.edu.ub.annaaula.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import co.edu.ub.annaaula.core.ui.moduloCrud
import co.edu.ub.annaaula.modulos.Modulos
import co.edu.ub.annaaula.modulos.consultas.ui.ConsultasViewModel
import co.edu.ub.annaaula.modulos.docentes.ui.DocentesViewModel
import co.edu.ub.annaaula.modulos.escuelas.ui.EscuelasViewModel
import co.edu.ub.annaaula.modulos.estudiantes.ui.EstudiantesViewModel
import co.edu.ub.annaaula.modulos.grupos.ui.GruposViewModel
import co.edu.ub.annaaula.modulos.materias.ui.MateriasViewModel
import co.edu.ub.annaaula.modulos.tareas.ui.TareasViewModel
import co.edu.ub.annaaula.ui.InicioScreen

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
