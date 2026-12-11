package co.edu.ub.annaaula.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.ub.annaaula.data.remote.mensajeUsuario
import co.edu.ub.annaaula.domain.usercase.ListarConsultasUseCase
import co.edu.ub.annaaula.domain.usercase.ListarEstudiantesUseCase
import co.edu.ub.annaaula.domain.usercase.ListarGruposUseCase
import co.edu.ub.annaaula.ui.state.PanelDocenteUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Panel del docente. Recorre las relaciones entre módulos con filtros por llave foránea:
 *   grupos?docenteId=  ->  estudiantes?grupoId=  ->  consultas?estudianteId=
 * y con eso calcula los números del panel. Nada está inventado: todo sale del servidor.
 */
@HiltViewModel
class PanelDocenteViewModel @Inject constructor(
    private val listarGrupos: ListarGruposUseCase,
    private val listarEstudiantes: ListarEstudiantesUseCase,
    private val listarConsultas: ListarConsultasUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(PanelDocenteUiState())
    val uiState = _uiState.asStateFlow()

    fun cargar(docenteId: Int) = viewModelScope.launch {
        _uiState.update { it.copy(cargando = true, error = null) }
        try {
            // 1) Los grupos que dirige el docente.
            val grupos = listarGrupos(if (docenteId > 0) mapOf("docenteId" to docenteId.toString()) else emptyMap())
            // 2) Los estudiantes de esos grupos.
            val estudiantes = grupos.flatMap { listarEstudiantes(mapOf("grupoId" to it.id.toString())) }
            // 3) Las consultas de esos estudiantes, de la más nueva a la más vieja.
            val consultas = estudiantes
                .flatMap { listarConsultas(mapOf("estudianteId" to it.id.toString())) }
                .sortedByDescending { it.creadoEn }

            // 4) Los números del panel.
            val porEstudiante = consultas.groupBy { it.estudianteId }
            _uiState.update {
                it.copy(
                    grupos = grupos.size,
                    estudiantes = estudiantes.size,
                    consultas = consultas,
                    estudiantesActivos = consultas.map { c -> c.estudianteId }.distinct().size,
                    sinRespuesta = consultas.count { c -> c.sinRespuesta },
                    masPreguntan = porEstudiante.map { (id, lista) -> (lista.first().estudianteNombre ?: "Estudiante $id") to lista.size }
                        .sortedByDescending { par -> par.second }
                        .take(3),
                    cargando = false
                )
            }
        } catch (e: Exception) {
            _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) }
        }
    }

    fun cambiarFiltro() = _uiState.update { it.copy(soloSinRespuesta = !it.soloSinRespuesta) }
}
