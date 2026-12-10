package co.edu.ub.annaaula.data.remote

import com.google.gson.JsonParser
import java.io.IOException
import java.net.SocketTimeoutException
import kotlinx.coroutines.CancellationException
import retrofit2.HttpException

/**
 * Mensaje para la persona a partir de un error de red. El servidor responde los errores como
 * { "error": "El campo Nombre es obligatorio" }: se muestra ese texto tal cual.
 */
fun Throwable.mensajeUsuario(): String = when (this) {
    is CancellationException -> throw this
    is HttpException -> {
        val cuerpo = runCatching { response()?.errorBody()?.string() }.getOrNull()
        val mensaje = cuerpo?.let {
            runCatching { JsonParser.parseString(it).asJsonObject.get("error").asString }.getOrNull()
        }
        mensaje ?: "El servidor respondió con un error (${code()})"
    }
    is SocketTimeoutException -> "El servidor tardó demasiado en responder. Intenta de nuevo."
    is IOException -> "No hay conexión con el servidor de Anna IA. Revisa que esté encendido y en la misma red."
    else -> message ?: "Ocurrió un error inesperado"
}
