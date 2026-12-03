package co.edu.ub.annaaula.domain.usecase.cuentas

import co.edu.ub.annaaula.domain.repository.AuthRepository
import javax.inject.Inject

/** PUT /api/v1/auth/usuarios/{id}/clave */
class RestablecerClaveUseCase @Inject constructor(private val repository: AuthRepository) {
    suspend operator fun invoke(id: Int, clave: String) = repository.restablecerClave(id, clave)
}
