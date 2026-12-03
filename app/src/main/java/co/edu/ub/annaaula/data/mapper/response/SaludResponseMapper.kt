package co.edu.ub.annaaula.data.mapper.response

import co.edu.ub.annaaula.data.remote.response.SaludResponse
import co.edu.ub.annaaula.domain.model.EstadoServidor

/** Respuesta de /health -> modelo de la app. */
fun SaludResponse.toDomain(direccion: String) = EstadoServidor(
    direccion = direccion,
    biblioteca = kiwix == true,
    anna = ollama == true
)
