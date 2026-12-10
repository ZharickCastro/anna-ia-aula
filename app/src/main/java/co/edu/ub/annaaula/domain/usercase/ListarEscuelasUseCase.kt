package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.repository.EscuelaRepository
import javax.inject.Inject

class ListarEscuelasUseCase @Inject constructor(private val repository: EscuelaRepository) {
    suspend operator fun invoke(filtros: Map<String, String> = emptyMap()) = repository.listar(filtros)
}
