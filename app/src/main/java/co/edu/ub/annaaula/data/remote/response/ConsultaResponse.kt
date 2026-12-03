package co.edu.ub.annaaula.data.remote.response

import com.google.gson.annotations.SerializedName

/** Respuesta del servidor: la forma EXACTA del JSON que devuelve /api/v1/consultas. */
data class ConsultaResponse(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("pregunta") val pregunta: String? = null,
    @SerializedName("estudianteId") val estudianteId: Int? = null,
    @SerializedName("estudianteNombre") val estudianteNombre: String? = null,
    @SerializedName("respuesta") val respuesta: String? = null,
    @SerializedName("fuentes") val fuentes: List<String>? = null,
    @SerializedName("creadoEn") val creadoEn: String? = null,
    @SerializedName("actualizadoEn") val actualizadoEn: String? = null
)
