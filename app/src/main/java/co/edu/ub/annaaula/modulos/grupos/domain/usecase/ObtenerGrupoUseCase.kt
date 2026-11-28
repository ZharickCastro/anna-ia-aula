package co.edu.ub.annaaula.modulos.grupos.domain.usecase

import co.edu.ub.annaaula.modulos.grupos.domain.repository.GrupoRepository
import javax.inject.Inject

/** GET /api/v1/grupos/{id} */
class ObtenerGrupoUseCase @Inject constructor(private val repository: GrupoRepository) {
    suspend operator fun invoke(id: Int) = repository.obtener(id)
}
