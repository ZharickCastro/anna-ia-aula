package co.edu.ub.annaaula.modulos.grupos.domain.usecase

import co.edu.ub.annaaula.modulos.grupos.domain.model.GrupoInput
import co.edu.ub.annaaula.modulos.grupos.domain.repository.GrupoRepository
import javax.inject.Inject

/** POST /api/v1/grupos */
class CrearGrupoUseCase @Inject constructor(private val repository: GrupoRepository) {
    suspend operator fun invoke(grupo: GrupoInput) = repository.crear(grupo)
}
