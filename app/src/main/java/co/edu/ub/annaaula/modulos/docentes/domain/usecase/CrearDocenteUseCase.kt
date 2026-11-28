package co.edu.ub.annaaula.modulos.docentes.domain.usecase

import co.edu.ub.annaaula.modulos.docentes.domain.model.DocenteInput
import co.edu.ub.annaaula.modulos.docentes.domain.repository.DocenteRepository
import javax.inject.Inject

/** POST /api/v1/docentes */
class CrearDocenteUseCase @Inject constructor(private val repository: DocenteRepository) {
    suspend operator fun invoke(docente: DocenteInput) = repository.crear(docente)
}
