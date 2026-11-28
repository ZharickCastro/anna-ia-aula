package co.edu.ub.annaaula.modulos.escuelas.domain.usecase

import co.edu.ub.annaaula.modulos.escuelas.domain.repository.EscuelaRepository
import javax.inject.Inject

/** DELETE /api/v1/escuelas/{id} */
class EliminarEscuelaUseCase @Inject constructor(private val repository: EscuelaRepository) {
    suspend operator fun invoke(id: Int) = repository.eliminar(id)
}
