package co.edu.ub.annaaula.domain.usecase.auth

import co.edu.ub.annaaula.domain.repository.AuthRepository
import javax.inject.Inject

/** Flujo que avisa cuando la sesión deja de valer, para volver a la pantalla de ingreso. */
class ObservarSesionVencidaUseCase @Inject constructor(private val repository: AuthRepository) {
    operator fun invoke() = repository.sesionVencida
}
