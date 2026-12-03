package co.edu.ub.annaaula.data.remote

import co.edu.ub.annaaula.data.remote.response.SaludResponse
import retrofit2.Response
import retrofit2.http.GET

/**
 * Estado del servidor de la escuela (GET /health).
 * Se pide como Response<> porque si la biblioteca o Anna están apagadas el servidor responde
 * 503, pero con el mismo JSON: así se puede leer igual.
 */
interface ServidorApi {
    @GET("health")
    suspend fun salud(): Response<SaludResponse>
}
