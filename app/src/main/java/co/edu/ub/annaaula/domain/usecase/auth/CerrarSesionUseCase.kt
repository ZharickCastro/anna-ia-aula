package co.edu.ub.annaaula.domain.usecase.auth

import co.edu.ub.annaaula.domain.repository.AuthRepository
import javax.inject.Inject

/** POST /api/v1/auth/logout */
class CerrarSesionUseCase @Inject constructor(private val repository: AuthRepository) {
    suspend operator fun invoke() = repository.cerrarSesion()
}
