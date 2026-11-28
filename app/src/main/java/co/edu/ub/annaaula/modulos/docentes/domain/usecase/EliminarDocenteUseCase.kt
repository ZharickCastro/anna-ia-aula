package co.edu.ub.annaaula.modulos.docentes.domain.usecase

import co.edu.ub.annaaula.modulos.docentes.domain.repository.DocenteRepository
import javax.inject.Inject

/** DELETE /api/v1/docentes/{id} */
class EliminarDocenteUseCase @Inject constructor(private val repository: DocenteRepository) {
    suspend operator fun invoke(id: Int) = repository.eliminar(id)
}
