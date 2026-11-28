package co.edu.ub.annaaula.modulos.docentes.data.remote

import co.edu.ub.annaaula.modulos.docentes.data.remote.dto.DocenteDto
import co.edu.ub.annaaula.modulos.docentes.data.remote.dto.DocenteRequest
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
    suspend fun listar(@QueryMap filtros: Map<String, String>): List<DocenteDto>

    @GET("api/v1/docentes/{id}")
    suspend fun obtener(@Path("id") id: Int): DocenteDto

    @POST("api/v1/docentes")
    suspend fun crear(@Body docente: DocenteRequest): DocenteDto

    @PUT("api/v1/docentes/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body docente: DocenteRequest): DocenteDto

    @DELETE("api/v1/docentes/{id}")
    suspend fun eliminar(@Path("id") id: Int): Response<Unit>
}
