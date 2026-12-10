package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.repository.GrupoRepository
import javax.inject.Inject

class ListarGruposUseCase @Inject constructor(private val repository: GrupoRepository) {
    suspend operator fun invoke(filtros: Map<String, String> = emptyMap()) = repository.listar(filtros)
}
