package co.edu.ub.annaaula.modulos.estudiantes.domain.usecase

import co.edu.ub.annaaula.modulos.estudiantes.domain.model.EstudianteInput
import co.edu.ub.annaaula.modulos.estudiantes.domain.repository.EstudianteRepository
import javax.inject.Inject

/** POST /api/v1/estudiantes */
class CrearEstudianteUseCase @Inject constructor(private val repository: EstudianteRepository) {
    suspend operator fun invoke(estudiante: EstudianteInput) = repository.crear(estudiante)
}
