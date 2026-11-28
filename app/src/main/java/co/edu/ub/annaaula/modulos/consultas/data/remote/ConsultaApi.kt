package co.edu.ub.annaaula.modulos.consultas.data.remote

import co.edu.ub.annaaula.modulos.consultas.data.remote.dto.ConsultaDto
import co.edu.ub.annaaula.modulos.consultas.data.remote.dto.ConsultaRequest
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
    suspend fun listar(@QueryMap filtros: Map<String, String>): List<ConsultaDto>

    @GET("api/v1/consultas/{id}")
    suspend fun obtener(@Path("id") id: Int): ConsultaDto

    @POST("api/v1/consultas")
    suspend fun crear(@Body consulta: ConsultaRequest): ConsultaDto

    @PUT("api/v1/consultas/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body consulta: ConsultaRequest): ConsultaDto

    @DELETE("api/v1/consultas/{id}")
    suspend fun eliminar(@Path("id") id: Int): Response<Unit>
}
