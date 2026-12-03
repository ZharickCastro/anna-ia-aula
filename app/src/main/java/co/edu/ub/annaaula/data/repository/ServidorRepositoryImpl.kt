package co.edu.ub.annaaula.data.repository

import co.edu.ub.annaaula.data.mapper.response.toDomain
import co.edu.ub.annaaula.data.remote.ServidorApi
import co.edu.ub.annaaula.data.remote.response.SaludResponse
import co.edu.ub.annaaula.di.NetworkModule
import co.edu.ub.annaaula.domain.model.EstadoServidor
import co.edu.ub.annaaula.domain.repository.ServidorRepository
import com.google.gson.Gson
import javax.inject.Inject
import retrofit2.HttpException

/**
 * Pide GET /health. Con 200 (todo encendido) el JSON viene en body(); con 503 (algo apagado)
 * viene en errorBody(), y se lee con Gson. Si no hay conexión, Retrofit lanza IOException.
 */
class ServidorRepositoryImpl @Inject constructor(
    private val api: ServidorApi,
    private val gson: Gson
) : ServidorRepository {

    override suspend fun estado(): EstadoServidor {
        val respuesta = api.salud()
        val cuerpo = respuesta.body()
            ?: respuesta.errorBody()?.string()?.let { gson.fromJson(it, SaludResponse::class.java) }
            ?: throw HttpException(respuesta)
        return cuerpo.toDomain(NetworkModule.BASE_URL)
    }
}
