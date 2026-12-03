package co.edu.ub.annaaula.domain.usecase.cuentas

import co.edu.ub.annaaula.domain.model.CuentaInput
import co.edu.ub.annaaula.domain.repository.AuthRepository
import javax.inject.Inject

/** POST /api/v1/auth/usuarios */
class CrearCuentaUseCase @Inject constructor(private val repository: AuthRepository) {
    suspend operator fun invoke(cuenta: CuentaInput) = repository.crearCuenta(cuenta)
}
