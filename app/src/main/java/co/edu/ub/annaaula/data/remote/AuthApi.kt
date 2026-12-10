package co.edu.ub.annaaula.data.remote

import co.edu.ub.annaaula.data.remote.request.CambiarClaveRequest
import co.edu.ub.annaaula.data.remote.request.CuentaRequest
import co.edu.ub.annaaula.data.remote.request.IngresoEstudianteRequest
import co.edu.ub.annaaula.data.remote.request.LoginRequest
import co.edu.ub.annaaula.data.remote.request.RestablecerClaveRequest
import co.edu.ub.annaaula.data.remote.response.CuentaResponse
import co.edu.ub.annaaula.data.remote.response.EstudianteIngresoResponse
import co.edu.ub.annaaula.data.remote.response.SesionResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.Header
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface AuthApi {
    @GET("api/v1/auth/estudiantes")
    suspend fun estudiantes(): List<EstudianteIngresoResponse>

    @POST("api/v1/auth/estudiante")
    suspend fun ingresarEstudiante(@Body cuerpo: IngresoEstudianteRequest): SesionResponse

    @POST("api/v1/auth/login")
    suspend fun login(@Body cuerpo: LoginRequest): SesionResponse

    @GET("api/v1/auth/sesion")
    suspend fun sesion(): SesionResponse

    @POST("api/v1/auth/logout")
    suspend fun logout(@Header("Authorization") autorizacion: String): Response<Unit>

    @PUT("api/v1/auth/clave")
    suspend fun cambiarClave(@Body cuerpo: CambiarClaveRequest): SesionResponse

    @GET("api/v1/auth/usuarios")
    suspend fun cuentas(): List<CuentaResponse>

    @POST("api/v1/auth/usuarios")
    suspend fun crearCuenta(@Body cuerpo: CuentaRequest): CuentaResponse

    @PUT("api/v1/auth/usuarios/{id}/clave")
    suspend fun restablecerClave(@Path("id") id: Int, @Body cuerpo: RestablecerClaveRequest): CuentaResponse

    @DELETE("api/v1/auth/usuarios/{id}")
    suspend fun eliminarCuenta(@Path("id") id: Int): Response<Unit>
}
