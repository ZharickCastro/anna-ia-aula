package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.repository.ConsultaRepository
import javax.inject.Inject

class ListarConsultasUseCase @Inject constructor(private val repository: ConsultaRepository) {
    suspend operator fun invoke(filtros: Map<String, String> = emptyMap()) = repository.listar(filtros)
}
