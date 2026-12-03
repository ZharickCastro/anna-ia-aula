package co.edu.ub.annaaula.data.remote.response

import com.google.gson.annotations.SerializedName

/** Respuesta del servidor: la forma EXACTA del JSON que devuelve /api/v1/estudiantes. */
data class EstudianteResponse(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("documento") val documento: String? = null,
    @SerializedName("fechaNacimiento") val fechaNacimiento: String? = null,
    @SerializedName("acudiente") val acudiente: String? = null,
    @SerializedName("grupoId") val grupoId: Int? = null,
    @SerializedName("grupoNombre") val grupoNombre: String? = null,
    @SerializedName("creadoEn") val creadoEn: String? = null,
    @SerializedName("actualizadoEn") val actualizadoEn: String? = null
)
