package co.edu.ub.annaaula.modulos.escuelas.domain.usecase

import co.edu.ub.annaaula.modulos.escuelas.domain.repository.EscuelaRepository
import javax.inject.Inject

/** GET /api/v1/escuelas */
class ListarEscuelasUseCase @Inject constructor(private val repository: EscuelaRepository) {
    suspend operator fun invoke(filtros: Map<String, String> = emptyMap()) = repository.listar(filtros)
}
