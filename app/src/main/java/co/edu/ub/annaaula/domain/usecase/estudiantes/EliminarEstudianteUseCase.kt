package co.edu.ub.annaaula.domain.usecase.estudiantes

import co.edu.ub.annaaula.domain.repository.EstudianteRepository
import javax.inject.Inject

/** DELETE /api/v1/estudiantes/{id} */
class EliminarEstudianteUseCase @Inject constructor(private val repository: EstudianteRepository) {
    suspend operator fun invoke(id: Int) = repository.eliminar(id)
}
