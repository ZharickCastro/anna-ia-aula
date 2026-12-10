package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.repository.DocenteRepository
import javax.inject.Inject

class ListarDocentesUseCase @Inject constructor(private val repository: DocenteRepository) {
    suspend operator fun invoke(filtros: Map<String, String> = emptyMap()) = repository.listar(filtros)
}
