package co.edu.ub.annaaula.domain.usecase.cuentas

import co.edu.ub.annaaula.domain.repository.AuthRepository
import javax.inject.Inject

/** DELETE /api/v1/auth/usuarios/{id} */
class EliminarCuentaUseCase @Inject constructor(private val repository: AuthRepository) {
    suspend operator fun invoke(id: Int) = repository.eliminarCuenta(id)
}
