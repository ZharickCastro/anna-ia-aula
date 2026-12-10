package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.repository.TareaRepository
import javax.inject.Inject

/** DELETE /api/v1/tareas/{id} */
class EliminarTareaUseCase @Inject constructor(private val repository: TareaRepository) {
    suspend operator fun invoke(id: Int) = repository.eliminar(id)
}
