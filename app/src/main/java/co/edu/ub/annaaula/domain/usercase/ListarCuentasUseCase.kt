package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.repository.AuthRepository
import javax.inject.Inject

/** GET /api/v1/auth/usuarios */
class ListarCuentasUseCase @Inject constructor(private val repository: AuthRepository) {
    suspend operator fun invoke() = repository.cuentas()
}
