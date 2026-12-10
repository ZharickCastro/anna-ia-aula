package co.edu.ub.annaaula.ui.viewModel

import co.edu.ub.annaaula.domain.model.Materia
import co.edu.ub.annaaula.domain.model.MateriaInput
import co.edu.ub.annaaula.domain.usercase.ActualizarMateriaUseCase
import co.edu.ub.annaaula.domain.usercase.CrearMateriaUseCase
import co.edu.ub.annaaula.domain.usercase.EliminarMateriaUseCase
import co.edu.ub.annaaula.domain.usercase.ListarMateriasUseCase
import co.edu.ub.annaaula.domain.usercase.ObtenerMateriaUseCase
import co.edu.ub.annaaula.domain.usercase.ListarTareasUseCase
import co.edu.ub.annaaula.ui.state.CampoForm
import co.edu.ub.annaaula.ui.state.SeccionRelacionada
import co.edu.ub.annaaula.ui.state.TipoCampo
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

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

    override suspend fun relacionados(id: Int) = listOf(
        SeccionRelacionada("Tareas", "tareas", listarTareas(mapOf("materiaId" to id.toString())).map { it.resumen() })
    )
}
