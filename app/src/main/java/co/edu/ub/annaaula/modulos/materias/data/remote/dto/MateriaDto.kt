package co.edu.ub.annaaula.modulos.materias.data.remote.dto

import com.google.gson.annotations.SerializedName

// DTOs: la forma EXACTA del JSON de /api/v1/materias.

data class MateriaDto(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("descripcion") val descripcion: String? = null,
    @SerializedName("creadoEn") val creadoEn: String? = null,
    @SerializedName("actualizadoEn") val actualizadoEn: String? = null
)

data class MateriaRequest(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("descripcion") val descripcion: String?
)
