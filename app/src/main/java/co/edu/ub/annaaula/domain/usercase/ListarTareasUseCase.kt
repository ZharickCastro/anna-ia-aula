package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.repository.TareaRepository
import javax.inject.Inject

/** GET /api/v1/tareas */
class ListarTareasUseCase @Inject constructor(private val repository: TareaRepository) {
    suspend operator fun invoke(filtros: Map<String, String> = emptyMap()) = repository.listar(filtros)
}
