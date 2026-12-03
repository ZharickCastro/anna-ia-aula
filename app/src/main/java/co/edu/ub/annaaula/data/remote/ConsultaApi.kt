package co.edu.ub.annaaula.data.remote

import co.edu.ub.annaaula.data.remote.request.ConsultaRequest
import co.edu.ub.annaaula.data.remote.response.ConsultaResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.QueryMap

/** CRUD de consultas: un endpoint del servidor por cada operación. */
interface ConsultaApi {
    // Filtros: estudianteId, q
    @GET("api/v1/consultas")
    suspend fun listar(@QueryMap filtros: Map<String, String>): List<ConsultaResponse>

    @GET("api/v1/consultas/{id}")
    suspend fun obtener(@Path("id") id: Int): ConsultaResponse

    @POST("api/v1/consultas")
    suspend fun crear(@Body consulta: ConsultaRequest): ConsultaResponse

    @PUT("api/v1/consultas/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body consulta: ConsultaRequest): ConsultaResponse

    @DELETE("api/v1/consultas/{id}")
    suspend fun eliminar(@Path("id") id: Int): Response<Unit>
}
