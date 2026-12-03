package co.edu.ub.annaaula.domain.usecase.grupos

import co.edu.ub.annaaula.domain.model.GrupoInput
import co.edu.ub.annaaula.domain.repository.GrupoRepository
import javax.inject.Inject

/** PUT /api/v1/grupos/{id} */
class ActualizarGrupoUseCase @Inject constructor(private val repository: GrupoRepository) {
    suspend operator fun invoke(id: Int, grupo: GrupoInput) = repository.actualizar(id, grupo)
}
