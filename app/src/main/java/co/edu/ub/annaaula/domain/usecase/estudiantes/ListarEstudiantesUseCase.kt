package co.edu.ub.annaaula.domain.usecase.estudiantes

import co.edu.ub.annaaula.domain.repository.EstudianteRepository
import javax.inject.Inject

/** GET /api/v1/estudiantes */
class ListarEstudiantesUseCase @Inject constructor(private val repository: EstudianteRepository) {
    suspend operator fun invoke(filtros: Map<String, String> = emptyMap()) = repository.listar(filtros)
}
