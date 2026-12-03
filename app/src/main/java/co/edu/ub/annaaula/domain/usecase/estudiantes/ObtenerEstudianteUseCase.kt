package co.edu.ub.annaaula.domain.usecase.estudiantes

import co.edu.ub.annaaula.domain.repository.EstudianteRepository
import javax.inject.Inject

/** GET /api/v1/estudiantes/{id} */
class ObtenerEstudianteUseCase @Inject constructor(private val repository: EstudianteRepository) {
    suspend operator fun invoke(id: Int) = repository.obtener(id)
}
