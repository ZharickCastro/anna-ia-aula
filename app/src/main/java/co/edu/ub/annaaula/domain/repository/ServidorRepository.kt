package co.edu.ub.annaaula.domain.repository

import co.edu.ub.annaaula.domain.model.EstadoServidor

/** Contrato para preguntar por el estado del servidor de la escuela. */
interface ServidorRepository {
    suspend fun estado(): EstadoServidor
}
