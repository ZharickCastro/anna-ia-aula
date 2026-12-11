package co.edu.ub.annaaula.data.remote

import co.edu.ub.annaaula.data.local.SesionLocal
import javax.inject.Inject
import okhttp3.Interceptor
import okhttp3.Response

/**
 * Se ejecuta en CADA petición de Retrofit:
 *  1) le agrega "Authorization: Bearer <token>" si hay sesión;
 *  2) si el servidor responde 401 (la sesión venció o la cerraron), borra la sesión guardada.
 * Así ninguna API tiene que preocuparse por el token.
 */
class AutorizacionInterceptor @Inject constructor(
    private val sesionLocal: SesionLocal
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val token = sesionLocal.token
        val peticion = chain.request().newBuilder().apply {
            if (token != null && chain.request().header("Authorization") == null) header("Authorization", "Bearer $token")
        }.build()

        val respuesta = chain.proceed(peticion)
        val esIngreso = peticion.url.encodedPath.let { it.endsWith("/auth/login") || it.endsWith("/auth/estudiante") }
        if (respuesta.code == 401 && token != null && !esIngreso && peticion.header("Authorization") == "Bearer $token") {
            sesionLocal.marcarVencida(token)
        }
        return respuesta
    }
}
