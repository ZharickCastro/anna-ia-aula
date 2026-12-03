package co.edu.ub.annaaula.domain.usecase.auth

import co.edu.ub.annaaula.domain.repository.AuthRepository
import javax.inject.Inject

/** GET /api/v1/auth/sesion con el token guardado en el celular. */
class RestaurarSesionUseCase @Inject constructor(private val repository: AuthRepository) {
    suspend operator fun invoke() = repository.restaurar()
}
