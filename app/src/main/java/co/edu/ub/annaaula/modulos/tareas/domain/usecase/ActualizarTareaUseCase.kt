package co.edu.ub.annaaula.modulos.tareas.domain.usecase

import co.edu.ub.annaaula.modulos.tareas.domain.model.TareaInput
import co.edu.ub.annaaula.modulos.tareas.domain.repository.TareaRepository
import javax.inject.Inject

/** PUT /api/v1/tareas/{id} */
class ActualizarTareaUseCase @Inject constructor(private val repository: TareaRepository) {
    suspend operator fun invoke(id: Int, tarea: TareaInput) = repository.actualizar(id, tarea)
}
