package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.repository.EscuelaRepository
import javax.inject.Inject

class ObtenerEscuelaUseCase @Inject constructor(private val repository: EscuelaRepository) {
    suspend operator fun invoke(id: Int) = repository.obtener(id)
}
