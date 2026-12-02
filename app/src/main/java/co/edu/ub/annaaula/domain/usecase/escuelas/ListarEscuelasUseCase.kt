package co.edu.ub.annaaula.domain.usecase.escuelas

import co.edu.ub.annaaula.domain.repository.EscuelaRepository
import javax.inject.Inject

/** GET /api/v1/escuelas */
class ListarEscuelasUseCase @Inject constructor(private val repository: EscuelaRepository) {
    suspend operator fun invoke(filtros: Map<String, String> = emptyMap()) = repository.listar(filtros)
}
