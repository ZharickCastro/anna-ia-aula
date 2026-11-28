package co.edu.ub.annaaula.modulos.tareas.domain.usecase

import co.edu.ub.annaaula.modulos.tareas.domain.model.TareaInput
import co.edu.ub.annaaula.modulos.tareas.domain.repository.TareaRepository
import javax.inject.Inject

/** POST /api/v1/tareas */
class CrearTareaUseCase @Inject constructor(private val repository: TareaRepository) {
    suspend operator fun invoke(tarea: TareaInput) = repository.crear(tarea)
}
