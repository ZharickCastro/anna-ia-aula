package co.edu.ub.annaaula.modulos.docentes.domain.usecase

import co.edu.ub.annaaula.modulos.docentes.domain.model.DocenteInput
import co.edu.ub.annaaula.modulos.docentes.domain.repository.DocenteRepository
import javax.inject.Inject

/** PUT /api/v1/docentes/{id} */
class ActualizarDocenteUseCase @Inject constructor(private val repository: DocenteRepository) {
    suspend operator fun invoke(id: Int, docente: DocenteInput) = repository.actualizar(id, docente)
}
