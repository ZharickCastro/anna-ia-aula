package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.repository.DocenteRepository
import javax.inject.Inject

class ObtenerDocenteUseCase @Inject constructor(private val repository: DocenteRepository) {
    suspend operator fun invoke(id: Int) = repository.obtener(id)
}
