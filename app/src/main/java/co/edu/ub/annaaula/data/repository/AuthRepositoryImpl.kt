package co.edu.ub.annaaula.data.repository

import co.edu.ub.annaaula.data.local.SesionLocal
import co.edu.ub.annaaula.data.mapper.request.toRequest
import co.edu.ub.annaaula.data.mapper.response.toDomain
import co.edu.ub.annaaula.data.remote.AuthApi
import co.edu.ub.annaaula.data.remote.request.CambiarClaveRequest
import co.edu.ub.annaaula.data.remote.request.IngresoEstudianteRequest
import co.edu.ub.annaaula.data.remote.request.LoginRequest
import co.edu.ub.annaaula.data.remote.request.RestablecerClaveRequest
import co.edu.ub.annaaula.data.remote.response.SesionResponse
import co.edu.ub.annaaula.domain.model.Cuenta
import co.edu.ub.annaaula.domain.model.CuentaInput
import co.edu.ub.annaaula.domain.model.EstudianteIngreso
import co.edu.ub.annaaula.domain.model.Sesion
import co.edu.ub.annaaula.domain.repository.AuthRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import retrofit2.HttpException

/**
 * Implementación real: llama a /api/v1/auth y guarda el token en el celular (SesionLocal).
 * La contraseña solo viaja al servidor al ingresar; la app no la guarda.
 */
class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApi,
    private val sesionLocal: SesionLocal
) : AuthRepository {

    override val sesionVencida: Flow<Unit> = sesionLocal.vencida

    override suspend fun estudiantesParaIngreso(): List<EstudianteIngreso> =
        api.estudiantes().map { it.toDomain() }

    override suspend fun ingresarEstudiante(estudianteId: Int): Sesion =
        guardar(api.ingresarEstudiante(IngresoEstudianteRequest(estudianteId)))

    override suspend fun iniciarSesion(usuario: String, clave: String): Sesion =
        guardar(api.login(LoginRequest(usuario.trim().lowercase(), clave)))

    override suspend fun restaurar(): Sesion? {
        if (sesionLocal.token == null) return null
        return try {
            api.sesion().toDomain()
        } catch (e: HttpException) {
            if (e.code() == 401) null else throw e   // 401: venció (el interceptor ya la borró)
        }
    }

    override suspend fun cerrarSesion() {
        try {
            api.logout()
        } finally {
            sesionLocal.borrar()   // aunque no haya conexión, en el celular se cierra igual
        }
    }

    override suspend fun cambiarClave(actual: String, nueva: String) {
        // El servidor cierra las sesiones viejas y devuelve una nueva.
        guardar(api.cambiarClave(CambiarClaveRequest(actual, nueva)))
    }

    override suspend fun cuentas(): List<Cuenta> = api.cuentas().map { it.toDomain() }

    override suspend fun crearCuenta(cuenta: CuentaInput): Cuenta = api.crearCuenta(cuenta.toRequest()).toDomain()

    override suspend fun restablecerClave(id: Int, clave: String): Cuenta =
        api.restablecerClave(id, RestablecerClaveRequest(clave)).toDomain()

    override suspend fun eliminarCuenta(id: Int) {
        val respuesta = api.eliminarCuenta(id)
        if (!respuesta.isSuccessful) throw HttpException(respuesta)
    }

    private fun guardar(respuesta: SesionResponse): Sesion {
        respuesta.token?.let(sesionLocal::guardar)
        return respuesta.toDomain()
    }
}
