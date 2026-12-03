package co.edu.ub.annaaula.data.remote

import co.edu.ub.annaaula.data.remote.request.MateriaRequest
import co.edu.ub.annaaula.data.remote.response.MateriaResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.QueryMap

/** CRUD de materias: un endpoint del servidor por cada operación. */
interface MateriaApi {
    // Filtros: q
    @GET("api/v1/materias")
    suspend fun listar(@QueryMap filtros: Map<String, String>): List<MateriaResponse>

    @GET("api/v1/materias/{id}")
    suspend fun obtener(@Path("id") id: Int): MateriaResponse

    @POST("api/v1/materias")
    suspend fun crear(@Body materia: MateriaRequest): MateriaResponse

    @PUT("api/v1/materias/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body materia: MateriaRequest): MateriaResponse

    @DELETE("api/v1/materias/{id}")
    suspend fun eliminar(@Path("id") id: Int): Response<Unit>
}
