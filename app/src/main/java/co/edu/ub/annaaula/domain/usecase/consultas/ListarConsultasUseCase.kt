package co.edu.ub.annaaula.domain.usecase.consultas

import co.edu.ub.annaaula.domain.repository.ConsultaRepository
import javax.inject.Inject

/** GET /api/v1/consultas */
class ListarConsultasUseCase @Inject constructor(private val repository: ConsultaRepository) {
    suspend operator fun invoke(filtros: Map<String, String> = emptyMap()) = repository.listar(filtros)
}
