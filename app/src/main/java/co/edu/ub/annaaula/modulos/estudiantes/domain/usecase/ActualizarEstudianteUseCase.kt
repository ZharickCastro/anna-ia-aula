package co.edu.ub.annaaula.modulos.estudiantes.domain.usecase

import co.edu.ub.annaaula.modulos.estudiantes.domain.model.EstudianteInput
import co.edu.ub.annaaula.modulos.estudiantes.domain.repository.EstudianteRepository
import javax.inject.Inject

/** PUT /api/v1/estudiantes/{id} */
class ActualizarEstudianteUseCase @Inject constructor(private val repository: EstudianteRepository) {
    suspend operator fun invoke(id: Int, estudiante: EstudianteInput) = repository.actualizar(id, estudiante)
}
