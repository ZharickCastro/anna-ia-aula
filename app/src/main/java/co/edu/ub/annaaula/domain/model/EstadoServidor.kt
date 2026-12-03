package co.edu.ub.annaaula.domain.model

/** Cómo está el servidor de la escuela: si responde, si la biblioteca y Anna están encendidas. */
data class EstadoServidor(
    val direccion: String,
    val biblioteca: Boolean,
    val anna: Boolean
)
