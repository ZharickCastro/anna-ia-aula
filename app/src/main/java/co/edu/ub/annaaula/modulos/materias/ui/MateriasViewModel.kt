package co.edu.ub.annaaula.modulos.materias.ui

import co.edu.ub.annaaula.core.domain.CampoForm
import co.edu.ub.annaaula.core.domain.SeccionRelacionada
import co.edu.ub.annaaula.core.domain.TipoCampo
import co.edu.ub.annaaula.core.domain.soloFecha
import co.edu.ub.annaaula.core.domain.texto
import co.edu.ub.annaaula.core.domain.textoONulo
import co.edu.ub.annaaula.core.ui.CrudViewModel
import co.edu.ub.annaaula.modulos.materias.domain.model.Materia
import co.edu.ub.annaaula.modulos.materias.domain.model.MateriaInput
import co.edu.ub.annaaula.modulos.materias.domain.model.resumen
import co.edu.ub.annaaula.modulos.materias.domain.usecase.ActualizarMateriaUseCase
import co.edu.ub.annaaula.modulos.materias.domain.usecase.CrearMateriaUseCase
import co.edu.ub.annaaula.modulos.materias.domain.usecase.EliminarMateriaUseCase
import co.edu.ub.annaaula.modulos.materias.domain.usecase.ListarMateriasUseCase
import co.edu.ub.annaaula.modulos.materias.domain.usecase.ObtenerMateriaUseCase
import co.edu.ub.annaaula.modulos.tareas.domain.model.resumen
import co.edu.ub.annaaula.modulos.tareas.domain.usecase.ListarTareasUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/** Módulo Materias: CRUD completo contra /api/v1/materias. */
@HiltViewModel
class MateriasViewModel @Inject constructor(
    private val listarMaterias: ListarMateriasUseCase,
    private val obtenerMateria: ObtenerMateriaUseCase,
    private val crearMateria: CrearMateriaUseCase,
    private val actualizarMateria: ActualizarMateriaUseCase,
    private val eliminarMateria: EliminarMateriaUseCase,
    private val listarTareas: ListarTareasUseCase
) : CrudViewModel<Materia>() {

    override val campos = listOf(
        CampoForm("nombre", "Nombre", TipoCampo.TEXTO, requerido = true),
        CampoForm("descripcion", "Descripción", TipoCampo.TEXTO_LARGO)
    )

    override suspend fun listar(busqueda: String) =
        listarMaterias(if (busqueda.isBlank()) emptyMap() else mapOf("q" to busqueda))

    override suspend fun obtener(id: Int) = obtenerMateria(id)

    override suspend fun crear(valores: Map<String, String>) = crearMateria(aInput(valores))

    override suspend fun actualizar(id: Int, valores: Map<String, String>) = actualizarMateria(id, aInput(valores))

    override suspend fun eliminarRegistro(id: Int) = eliminarMateria(id)

    private fun aInput(valores: Map<String, String>) = MateriaInput(
        nombre = valores.texto("nombre"),
        descripcion = valores.textoONulo("descripcion")
    )

    override fun idDe(item: Materia) = item.id
    override fun resumen(item: Materia) = item.resumen()
    override fun tituloDe(item: Materia) = item.nombre

    override fun filas(item: Materia) = listOf(
        "Nombre" to item.nombre,
        "Descripción" to item.descripcion.orEmpty(),
        "Creado" to item.creadoEn.soloFecha(),
        "Actualizado" to item.actualizadoEn.soloFecha()
    )

    override fun valoresDe(item: Materia) = mapOf(
        "nombre" to item.nombre,
        "descripcion" to item.descripcion.orEmpty()
    )

    // Lo que depende de este registro (por eso el servidor no deja borrarlo mientras exista).
    override suspend fun relacionados(id: Int) = listOf(
        SeccionRelacionada("Tareas", "tareas", listarTareas(mapOf("materiaId" to id.toString())).map { it.resumen() })
    )
}
