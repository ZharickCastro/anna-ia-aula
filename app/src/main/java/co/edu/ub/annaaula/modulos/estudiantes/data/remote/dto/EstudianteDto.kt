package co.edu.ub.annaaula.modulos.estudiantes.data.remote.dto

import com.google.gson.annotations.SerializedName

// DTOs: la forma EXACTA del JSON de /api/v1/estudiantes.

data class EstudianteDto(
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

data class EstudianteRequest(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("documento") val documento: String,
    @SerializedName("fechaNacimiento") val fechaNacimiento: String?,
    @SerializedName("acudiente") val acudiente: String?,
    @SerializedName("grupoId") val grupoId: Int
)
