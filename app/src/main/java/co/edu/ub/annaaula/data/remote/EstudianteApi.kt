package co.edu.ub.annaaula.data.remote

import co.edu.ub.annaaula.data.remote.request.EstudianteRequest
import co.edu.ub.annaaula.data.remote.response.EstudianteResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.QueryMap

/** CRUD de estudiantes: un endpoint del servidor por cada operación. */
interface EstudianteApi {
    // Filtros: grupoId, q
    @GET("api/v1/estudiantes")
    suspend fun listar(@QueryMap filtros: Map<String, String>): List<EstudianteResponse>

    @GET("api/v1/estudiantes/{id}")
    suspend fun obtener(@Path("id") id: Int): EstudianteResponse

    @POST("api/v1/estudiantes")
    suspend fun crear(@Body estudiante: EstudianteRequest): EstudianteResponse

    @PUT("api/v1/estudiantes/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body estudiante: EstudianteRequest): EstudianteResponse

    @DELETE("api/v1/estudiantes/{id}")
    suspend fun eliminar(@Path("id") id: Int): Response<Unit>
}
