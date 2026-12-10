package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.model.TareaInput
import co.edu.ub.annaaula.domain.repository.TareaRepository
import javax.inject.Inject

class CrearTareaUseCase @Inject constructor(private val repository: TareaRepository) {
    suspend operator fun invoke(tarea: TareaInput) = repository.crear(tarea)
}
