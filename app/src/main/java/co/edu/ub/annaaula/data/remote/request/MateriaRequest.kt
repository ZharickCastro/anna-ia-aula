package co.edu.ub.annaaula.data.remote.request

import com.google.gson.annotations.SerializedName

data class MateriaRequest(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("descripcion") val descripcion: String?
)
