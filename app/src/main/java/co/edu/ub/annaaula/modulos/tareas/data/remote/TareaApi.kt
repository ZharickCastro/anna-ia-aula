package co.edu.ub.annaaula.modulos.tareas.data.remote

import co.edu.ub.annaaula.modulos.tareas.data.remote.dto.TareaDto
import co.edu.ub.annaaula.modulos.tareas.data.remote.dto.TareaRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.QueryMap

/** CRUD de tareas: un endpoint del servidor por cada operación. */
interface TareaApi {
    // Filtros: estudianteId, materiaId, docenteId, q
    @GET("api/v1/tareas")
    suspend fun listar(@QueryMap filtros: Map<String, String>): List<TareaDto>

    @GET("api/v1/tareas/{id}")
    suspend fun obtener(@Path("id") id: Int): TareaDto

    @POST("api/v1/tareas")
    suspend fun crear(@Body tarea: TareaRequest): TareaDto

    @PUT("api/v1/tareas/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body tarea: TareaRequest): TareaDto

    @DELETE("api/v1/tareas/{id}")
    suspend fun eliminar(@Path("id") id: Int): Response<Unit>
}
