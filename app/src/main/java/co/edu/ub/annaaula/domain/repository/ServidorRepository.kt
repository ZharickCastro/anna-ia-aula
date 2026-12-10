package co.edu.ub.annaaula.domain.repository

import co.edu.ub.annaaula.domain.model.EstadoServidor

interface ServidorRepository {
    suspend fun estado(): EstadoServidor
}
