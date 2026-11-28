package co.edu.ub.annaaula.modulos.consultas.data.remote.dto

import com.google.gson.annotations.SerializedName

// DTOs: la forma EXACTA del JSON de /api/v1/consultas.

data class ConsultaDto(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("pregunta") val pregunta: String? = null,
    @SerializedName("estudianteId") val estudianteId: Int? = null,
    @SerializedName("estudianteNombre") val estudianteNombre: String? = null,
    @SerializedName("respuesta") val respuesta: String? = null,
    @SerializedName("fuentes") val fuentes: List<String>? = null,
    @SerializedName("creadoEn") val creadoEn: String? = null,
    @SerializedName("actualizadoEn") val actualizadoEn: String? = null
)

data class ConsultaRequest(
    @SerializedName("pregunta") val pregunta: String,
    @SerializedName("estudianteId") val estudianteId: Int
)
