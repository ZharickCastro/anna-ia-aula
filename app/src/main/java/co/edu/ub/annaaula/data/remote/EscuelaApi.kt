package co.edu.ub.annaaula.data.remote

import co.edu.ub.annaaula.data.remote.request.EscuelaRequest
import co.edu.ub.annaaula.data.remote.response.EscuelaResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.QueryMap

/** CRUD de escuelas: un endpoint del servidor por cada operación. */
interface EscuelaApi {
    // Filtros: q
    @GET("api/v1/escuelas")
    suspend fun listar(@QueryMap filtros: Map<String, String>): List<EscuelaResponse>

    @GET("api/v1/escuelas/{id}")
    suspend fun obtener(@Path("id") id: Int): EscuelaResponse

    @POST("api/v1/escuelas")
    suspend fun crear(@Body escuela: EscuelaRequest): EscuelaResponse

    @PUT("api/v1/escuelas/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body escuela: EscuelaRequest): EscuelaResponse

    @DELETE("api/v1/escuelas/{id}")
    suspend fun eliminar(@Path("id") id: Int): Response<Unit>
}
