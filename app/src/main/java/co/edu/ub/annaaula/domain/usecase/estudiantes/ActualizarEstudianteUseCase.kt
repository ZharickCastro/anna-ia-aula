package co.edu.ub.annaaula.domain.usecase.estudiantes

import co.edu.ub.annaaula.domain.model.EstudianteInput
import co.edu.ub.annaaula.domain.repository.EstudianteRepository
import javax.inject.Inject

/** PUT /api/v1/estudiantes/{id} */
class ActualizarEstudianteUseCase @Inject constructor(private val repository: EstudianteRepository) {
    suspend operator fun invoke(id: Int, estudiante: EstudianteInput) = repository.actualizar(id, estudiante)
}
