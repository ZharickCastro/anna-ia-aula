package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.repository.GrupoRepository
import javax.inject.Inject

class EliminarGrupoUseCase @Inject constructor(private val repository: GrupoRepository) {
    suspend operator fun invoke(id: Int) = repository.eliminar(id)
}
