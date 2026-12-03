package co.edu.ub.annaaula.data.remote.response

import com.google.gson.annotations.SerializedName

/** Respuesta del servidor: la forma EXACTA del JSON que devuelve /api/v1/escuelas. */
data class EscuelaResponse(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("municipio") val municipio: String? = null,
    @SerializedName("rancheria") val rancheria: String? = null,
    @SerializedName("creadoEn") val creadoEn: String? = null,
    @SerializedName("actualizadoEn") val actualizadoEn: String? = null
)
