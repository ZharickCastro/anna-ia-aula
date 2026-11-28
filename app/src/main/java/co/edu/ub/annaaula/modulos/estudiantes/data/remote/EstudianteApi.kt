package co.edu.ub.annaaula.modulos.estudiantes.data.remote

import co.edu.ub.annaaula.modulos.estudiantes.data.remote.dto.EstudianteDto
import co.edu.ub.annaaula.modulos.estudiantes.data.remote.dto.EstudianteRequest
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
    suspend fun listar(@QueryMap filtros: Map<String, String>): List<EstudianteDto>

    @GET("api/v1/estudiantes/{id}")
    suspend fun obtener(@Path("id") id: Int): EstudianteDto

    @POST("api/v1/estudiantes")
    suspend fun crear(@Body estudiante: EstudianteRequest): EstudianteDto

    @PUT("api/v1/estudiantes/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body estudiante: EstudianteRequest): EstudianteDto

    @DELETE("api/v1/estudiantes/{id}")
    suspend fun eliminar(@Path("id") id: Int): Response<Unit>
}
