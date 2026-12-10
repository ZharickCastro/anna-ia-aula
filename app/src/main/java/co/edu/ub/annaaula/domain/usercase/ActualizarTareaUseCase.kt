package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.model.TareaInput
import co.edu.ub.annaaula.domain.repository.TareaRepository
import javax.inject.Inject

/** PUT /api/v1/tareas/{id} */
class ActualizarTareaUseCase @Inject constructor(private val repository: TareaRepository) {
    suspend operator fun invoke(id: Int, tarea: TareaInput) = repository.actualizar(id, tarea)
}
