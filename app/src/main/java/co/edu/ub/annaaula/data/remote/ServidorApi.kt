package co.edu.ub.annaaula.data.remote

import co.edu.ub.annaaula.data.remote.response.SaludResponse
import retrofit2.Response
import retrofit2.http.GET

interface ServidorApi {
    @GET("health")
    suspend fun salud(): Response<SaludResponse>
}
