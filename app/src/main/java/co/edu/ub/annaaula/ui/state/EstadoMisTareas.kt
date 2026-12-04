package co.edu.ub.annaaula.ui.state

import co.edu.ub.annaaula.domain.model.Tarea

data class EstadoMisTareas(val tareas: List<Tarea> = emptyList(), val cargando: Boolean = true, val error: String? = null)
