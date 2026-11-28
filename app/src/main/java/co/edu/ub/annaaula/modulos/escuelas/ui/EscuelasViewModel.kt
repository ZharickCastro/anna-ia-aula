package co.edu.ub.annaaula.modulos.escuelas.ui

import co.edu.ub.annaaula.core.domain.CampoForm
import co.edu.ub.annaaula.core.domain.SeccionRelacionada
import co.edu.ub.annaaula.core.domain.TipoCampo
import co.edu.ub.annaaula.core.domain.soloFecha
import co.edu.ub.annaaula.core.domain.texto
import co.edu.ub.annaaula.core.domain.textoONulo
import co.edu.ub.annaaula.core.ui.CrudViewModel
import co.edu.ub.annaaula.modulos.docentes.domain.model.resumen
import co.edu.ub.annaaula.modulos.docentes.domain.usecase.ListarDocentesUseCase
import co.edu.ub.annaaula.modulos.escuelas.domain.model.Escuela
import co.edu.ub.annaaula.modulos.escuelas.domain.model.EscuelaInput
import co.edu.ub.annaaula.modulos.escuelas.domain.model.resumen
import co.edu.ub.annaaula.modulos.escuelas.domain.usecase.ActualizarEscuelaUseCase
import co.edu.ub.annaaula.modulos.escuelas.domain.usecase.CrearEscuelaUseCase
import co.edu.ub.annaaula.modulos.escuelas.domain.usecase.EliminarEscuelaUseCase
import co.edu.ub.annaaula.modulos.escuelas.domain.usecase.ListarEscuelasUseCase
import co.edu.ub.annaaula.modulos.escuelas.domain.usecase.ObtenerEscuelaUseCase
import co.edu.ub.annaaula.modulos.grupos.domain.model.resumen
import co.edu.ub.annaaula.modulos.grupos.domain.usecase.ListarGruposUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/** Módulo Escuelas: CRUD completo contra /api/v1/escuelas. */
@HiltViewModel
class EscuelasViewModel @Inject constructor(
    private val listarEscuelas: ListarEscuelasUseCase,
    private val obtenerEscuela: ObtenerEscuelaUseCase,
    private val crearEscuela: CrearEscuelaUseCase,
    private val actualizarEscuela: ActualizarEscuelaUseCase,
    private val eliminarEscuela: EliminarEscuelaUseCase,
    private val listarDocentes: ListarDocentesUseCase,
    private val listarGrupos: ListarGruposUseCase
) : CrudViewModel<Escuela>() {

    override val campos = listOf(
        CampoForm("nombre", "Nombre", TipoCampo.TEXTO, requerido = true),
        CampoForm("municipio", "Municipio", TipoCampo.OPCION, requerido = true, opciones = listOf("Uribia", "Manaure", "Maicao", "Riohacha", "Otro")),
        CampoForm("rancheria", "Ranchería", TipoCampo.TEXTO)
    )

    override suspend fun listar(busqueda: String) =
        listarEscuelas(if (busqueda.isBlank()) emptyMap() else mapOf("q" to busqueda))

    override suspend fun obtener(id: Int) = obtenerEscuela(id)

    override suspend fun crear(valores: Map<String, String>) = crearEscuela(aInput(valores))

    override suspend fun actualizar(id: Int, valores: Map<String, String>) = actualizarEscuela(id, aInput(valores))

    override suspend fun eliminarRegistro(id: Int) = eliminarEscuela(id)

    private fun aInput(valores: Map<String, String>) = EscuelaInput(
        nombre = valores.texto("nombre"),
        municipio = valores.texto("municipio"),
        rancheria = valores.textoONulo("rancheria")
    )

    override fun idDe(item: Escuela) = item.id
    override fun resumen(item: Escuela) = item.resumen()
    override fun tituloDe(item: Escuela) = item.nombre

    override fun filas(item: Escuela) = listOf(
        "Nombre" to item.nombre,
        "Municipio" to item.municipio,
        "Ranchería" to item.rancheria.orEmpty(),
        "Creado" to item.creadoEn.soloFecha(),
        "Actualizado" to item.actualizadoEn.soloFecha()
    )

    override fun valoresDe(item: Escuela) = mapOf(
        "nombre" to item.nombre,
        "municipio" to item.municipio,
        "rancheria" to item.rancheria.orEmpty()
    )

    // Lo que depende de este registro (por eso el servidor no deja borrarlo mientras exista).
    override suspend fun relacionados(id: Int) = listOf(
        SeccionRelacionada("Docentes", "docentes", listarDocentes(mapOf("escuelaId" to id.toString())).map { it.resumen() }),
        SeccionRelacionada("Grupos", "grupos", listarGrupos(mapOf("escuelaId" to id.toString())).map { it.resumen() })
    )
}
