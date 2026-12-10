package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.model.EstudianteInput
import co.edu.ub.annaaula.domain.repository.EstudianteRepository
import javax.inject.Inject

class CrearEstudianteUseCase @Inject constructor(private val repository: EstudianteRepository) {
    suspend operator fun invoke(estudiante: EstudianteInput) = repository.crear(estudiante)
}
