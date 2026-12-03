package co.edu.ub.annaaula.domain.usecase.grupos

import co.edu.ub.annaaula.domain.repository.GrupoRepository
import javax.inject.Inject

/** GET /api/v1/grupos/{id} */
class ObtenerGrupoUseCase @Inject constructor(private val repository: GrupoRepository) {
    suspend operator fun invoke(id: Int) = repository.obtener(id)
}
