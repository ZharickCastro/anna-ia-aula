package co.edu.ub.annaaula.domain.usecase.auth

import co.edu.ub.annaaula.domain.repository.AuthRepository
import javax.inject.Inject

/** PUT /api/v1/auth/clave */
class CambiarClaveUseCase @Inject constructor(private val repository: AuthRepository) {
    suspend operator fun invoke(actual: String, nueva: String) = repository.cambiarClave(actual, nueva)
}
