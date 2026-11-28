package co.edu.ub.annaaula.modulos.tareas.data.remote.dto

import com.google.gson.annotations.SerializedName

// DTOs: la forma EXACTA del JSON de /api/v1/tareas.

data class TareaDto(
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

data class TareaRequest(
    @SerializedName("titulo") val titulo: String,
    @SerializedName("descripcion") val descripcion: String?,
    @SerializedName("fechaEntrega") val fechaEntrega: String,
    @SerializedName("estado") val estado: String,
    @SerializedName("nota") val nota: Double?,
    @SerializedName("estudianteId") val estudianteId: Int,
    @SerializedName("materiaId") val materiaId: Int,
    @SerializedName("docenteId") val docenteId: Int
)
