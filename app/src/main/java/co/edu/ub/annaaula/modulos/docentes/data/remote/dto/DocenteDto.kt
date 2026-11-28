package co.edu.ub.annaaula.modulos.docentes.data.remote.dto

import com.google.gson.annotations.SerializedName

// DTOs: la forma EXACTA del JSON de /api/v1/docentes.

data class DocenteDto(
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

data class DocenteRequest(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("documento") val documento: String,
    @SerializedName("telefono") val telefono: String?,
    @SerializedName("especialidad") val especialidad: String?,
    @SerializedName("escuelaId") val escuelaId: Int
)
