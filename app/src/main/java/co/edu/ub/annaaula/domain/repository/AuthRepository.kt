package co.edu.ub.annaaula.domain.repository

import co.edu.ub.annaaula.domain.model.Cuenta
import co.edu.ub.annaaula.domain.model.CuentaInput
import co.edu.ub.annaaula.domain.model.EstudianteIngreso
import co.edu.ub.annaaula.domain.model.Sesion
import kotlinx.coroutines.flow.Flow

/** Contrato del módulo de autenticación: ingreso, sesión y cuentas de los docentes. */
interface AuthRepository {
    /** Avisa cuando el servidor rechaza la sesión (venció a las 8 horas o la cerraron). */
    val sesionVencida: Flow<Unit>

    suspend fun estudiantesParaIngreso(): List<EstudianteIngreso>
    suspend fun ingresarEstudiante(estudianteId: Int): Sesion
    suspend fun iniciarSesion(usuario: String, clave: String): Sesion
    /** La sesión guardada en el celular, si el servidor todavía la acepta; null si no hay. */
    suspend fun restaurar(): Sesion?
    suspend fun cerrarSesion()
    suspend fun cambiarClave(actual: String, nueva: String)

    suspend fun cuentas(): List<Cuenta>
    suspend fun crearCuenta(cuenta: CuentaInput): Cuenta
    suspend fun restablecerClave(id: Int, clave: String): Cuenta
    suspend fun eliminarCuenta(id: Int)
}
