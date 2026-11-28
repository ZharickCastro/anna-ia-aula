package co.edu.ub.annaaula.modulos.tareas.domain.usecase

import co.edu.ub.annaaula.modulos.tareas.domain.repository.TareaRepository
import javax.inject.Inject

/** GET /api/v1/tareas/{id} */
class ObtenerTareaUseCase @Inject constructor(private val repository: TareaRepository) {
    suspend operator fun invoke(id: Int) = repository.obtener(id)
}
