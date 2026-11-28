package co.edu.ub.annaaula.modulos.tareas.domain.usecase

import co.edu.ub.annaaula.modulos.tareas.domain.repository.TareaRepository
import javax.inject.Inject

/** GET /api/v1/tareas */
class ListarTareasUseCase @Inject constructor(private val repository: TareaRepository) {
    suspend operator fun invoke(filtros: Map<String, String> = emptyMap()) = repository.listar(filtros)
}
