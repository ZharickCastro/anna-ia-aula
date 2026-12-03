package co.edu.ub.annaaula.data.remote.response

import com.google.gson.annotations.SerializedName

/** Respuesta del servidor: la forma EXACTA del JSON que devuelve /api/v1/grupos. */
data class GrupoResponse(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("jornada") val jornada: String? = null,
    @SerializedName("anio") val anio: Int? = null,
    @SerializedName("escuelaId") val escuelaId: Int? = null,
    @SerializedName("docenteId") val docenteId: Int? = null,
    @SerializedName("escuelaNombre") val escuelaNombre: String? = null,
    @SerializedName("docenteNombre") val docenteNombre: String? = null,
    @SerializedName("creadoEn") val creadoEn: String? = null,
    @SerializedName("actualizadoEn") val actualizadoEn: String? = null
)
