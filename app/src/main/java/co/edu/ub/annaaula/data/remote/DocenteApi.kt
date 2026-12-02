package co.edu.ub.annaaula.data.remote

import co.edu.ub.annaaula.data.remote.request.DocenteRequest
import co.edu.ub.annaaula.data.remote.response.DocenteResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.QueryMap

/** CRUD de docentes: un endpoint del servidor por cada operación. */
interface DocenteApi {
    // Filtros: escuelaId, q
    @GET("api/v1/docentes")
    suspend fun listar(@QueryMap filtros: Map<String, String>): List<DocenteResponse>

    @GET("api/v1/docentes/{id}")
    suspend fun obtener(@Path("id") id: Int): DocenteResponse

    @POST("api/v1/docentes")
    suspend fun crear(@Body docente: DocenteRequest): DocenteResponse

    @PUT("api/v1/docentes/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body docente: DocenteRequest): DocenteResponse

    @DELETE("api/v1/docentes/{id}")
    suspend fun eliminar(@Path("id") id: Int): Response<Unit>
}
