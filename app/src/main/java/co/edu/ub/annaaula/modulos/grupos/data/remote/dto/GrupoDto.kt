package co.edu.ub.annaaula.modulos.grupos.data.remote.dto

import com.google.gson.annotations.SerializedName

// DTOs: la forma EXACTA del JSON de /api/v1/grupos.

data class GrupoDto(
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

data class GrupoRequest(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("jornada") val jornada: String,
    @SerializedName("anio") val anio: Int,
    @SerializedName("escuelaId") val escuelaId: Int,
    @SerializedName("docenteId") val docenteId: Int
)
