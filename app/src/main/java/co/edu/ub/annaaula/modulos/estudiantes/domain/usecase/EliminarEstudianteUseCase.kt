package co.edu.ub.annaaula.modulos.estudiantes.domain.usecase

import co.edu.ub.annaaula.modulos.estudiantes.domain.repository.EstudianteRepository
import javax.inject.Inject

/** DELETE /api/v1/estudiantes/{id} */
class EliminarEstudianteUseCase @Inject constructor(private val repository: EstudianteRepository) {
    suspend operator fun invoke(id: Int) = repository.eliminar(id)
}
