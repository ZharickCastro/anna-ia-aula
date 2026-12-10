package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.repository.TareaRepository
import javax.inject.Inject

class ObtenerTareaUseCase @Inject constructor(private val repository: TareaRepository) {
    suspend operator fun invoke(id: Int) = repository.obtener(id)
}
