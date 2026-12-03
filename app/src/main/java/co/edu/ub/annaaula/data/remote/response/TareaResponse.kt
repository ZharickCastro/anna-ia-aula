package co.edu.ub.annaaula.data.remote.response

import com.google.gson.annotations.SerializedName

/** Respuesta del servidor: la forma EXACTA del JSON que devuelve /api/v1/tareas. */
data class TareaResponse(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("titulo") val titulo: String? = null,
    @SerializedName("descripcion") val descripcion: String? = null,
    @SerializedName("fechaEntrega") val fechaEntrega: String? = null,
    @SerializedName("estado") val estado: String? = null,
    @SerializedName("nota") val nota: Double? = null,
    @SerializedName("estudianteId") val estudianteId: Int? = null,
    @SerializedName("materiaId") val materiaId: Int? = null,
    @SerializedName("docenteId") val docenteId: Int? = null,
    @SerializedName("estudianteNombre") val estudianteNombre: String? = null,
    @SerializedName("materiaNombre") val materiaNombre: String? = null,
    @SerializedName("docenteNombre") val docenteNombre: String? = null,
    @SerializedName("creadoEn") val creadoEn: String? = null,
    @SerializedName("actualizadoEn") val actualizadoEn: String? = null
)
