package co.edu.ub.annaaula.data.remote.response

import com.google.gson.annotations.SerializedName

/** Respuesta del servidor: la forma EXACTA del JSON que devuelve /api/v1/docentes. */
data class DocenteResponse(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("documento") val documento: String? = null,
    @SerializedName("telefono") val telefono: String? = null,
    @SerializedName("especialidad") val especialidad: String? = null,
    @SerializedName("escuelaId") val escuelaId: Int? = null,
    @SerializedName("escuelaNombre") val escuelaNombre: String? = null,
    @SerializedName("creadoEn") val creadoEn: String? = null,
    @SerializedName("actualizadoEn") val actualizadoEn: String? = null
)
