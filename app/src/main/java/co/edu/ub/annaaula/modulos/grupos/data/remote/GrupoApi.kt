package co.edu.ub.annaaula.modulos.grupos.data.remote

import co.edu.ub.annaaula.modulos.grupos.data.remote.dto.GrupoDto
import co.edu.ub.annaaula.modulos.grupos.data.remote.dto.GrupoRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.QueryMap

/** CRUD de grupos: un endpoint del servidor por cada operación. */
interface GrupoApi {
    // Filtros: escuelaId, docenteId, q
    @GET("api/v1/grupos")
    suspend fun listar(@QueryMap filtros: Map<String, String>): List<GrupoDto>

    @GET("api/v1/grupos/{id}")
    suspend fun obtener(@Path("id") id: Int): GrupoDto

    @POST("api/v1/grupos")
    suspend fun crear(@Body grupo: GrupoRequest): GrupoDto

    @PUT("api/v1/grupos/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body grupo: GrupoRequest): GrupoDto

    @DELETE("api/v1/grupos/{id}")
    suspend fun eliminar(@Path("id") id: Int): Response<Unit>
}
