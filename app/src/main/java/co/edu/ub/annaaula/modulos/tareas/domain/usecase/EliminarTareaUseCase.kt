package co.edu.ub.annaaula.modulos.tareas.domain.usecase

import co.edu.ub.annaaula.modulos.tareas.domain.repository.TareaRepository
import javax.inject.Inject

/** DELETE /api/v1/tareas/{id} */
class EliminarTareaUseCase @Inject constructor(private val repository: TareaRepository) {
    suspend operator fun invoke(id: Int) = repository.eliminar(id)
}
