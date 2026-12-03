package co.edu.ub.annaaula.domain.usecase.estudiantes

import co.edu.ub.annaaula.domain.model.EstudianteInput
import co.edu.ub.annaaula.domain.repository.EstudianteRepository
import javax.inject.Inject

/** POST /api/v1/estudiantes */
class CrearEstudianteUseCase @Inject constructor(private val repository: EstudianteRepository) {
    suspend operator fun invoke(estudiante: EstudianteInput) = repository.crear(estudiante)
}
