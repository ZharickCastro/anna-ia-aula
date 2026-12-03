package co.edu.ub.annaaula.domain.usecase.docentes

import co.edu.ub.annaaula.domain.repository.DocenteRepository
import javax.inject.Inject

/** GET /api/v1/docentes */
class ListarDocentesUseCase @Inject constructor(private val repository: DocenteRepository) {
    suspend operator fun invoke(filtros: Map<String, String> = emptyMap()) = repository.listar(filtros)
}
