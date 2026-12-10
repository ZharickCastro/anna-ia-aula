package co.edu.ub.annaaula.data.remote.response

import com.google.gson.annotations.SerializedName

data class MateriaResponse(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("descripcion") val descripcion: String? = null,
    @SerializedName("creadoEn") val creadoEn: String? = null,
    @SerializedName("actualizadoEn") val actualizadoEn: String? = null
)
