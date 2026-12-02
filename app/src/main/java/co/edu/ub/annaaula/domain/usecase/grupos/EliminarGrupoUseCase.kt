package co.edu.ub.annaaula.domain.usecase.grupos

import co.edu.ub.annaaula.domain.repository.GrupoRepository
import javax.inject.Inject

/** DELETE /api/v1/grupos/{id} */
class EliminarGrupoUseCase @Inject constructor(private val repository: GrupoRepository) {
    suspend operator fun invoke(id: Int) = repository.eliminar(id)
}
