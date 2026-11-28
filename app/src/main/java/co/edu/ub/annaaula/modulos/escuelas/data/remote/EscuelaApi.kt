package co.edu.ub.annaaula.modulos.escuelas.data.remote

import co.edu.ub.annaaula.modulos.escuelas.data.remote.dto.EscuelaDto
import co.edu.ub.annaaula.modulos.escuelas.data.remote.dto.EscuelaRequest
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
    suspend fun listar(@QueryMap filtros: Map<String, String>): List<EscuelaDto>

    @GET("api/v1/escuelas/{id}")
    suspend fun obtener(@Path("id") id: Int): EscuelaDto

    @POST("api/v1/escuelas")
    suspend fun crear(@Body escuela: EscuelaRequest): EscuelaDto

    @PUT("api/v1/escuelas/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body escuela: EscuelaRequest): EscuelaDto

    @DELETE("api/v1/escuelas/{id}")
    suspend fun eliminar(@Path("id") id: Int): Response<Unit>
}
