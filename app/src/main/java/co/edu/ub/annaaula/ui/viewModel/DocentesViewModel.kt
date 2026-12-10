package co.edu.ub.annaaula.ui.viewModel

import co.edu.ub.annaaula.domain.model.Docente
import co.edu.ub.annaaula.domain.model.DocenteInput
import co.edu.ub.annaaula.domain.usercase.ActualizarDocenteUseCase
import co.edu.ub.annaaula.domain.usercase.CrearDocenteUseCase
import co.edu.ub.annaaula.domain.usercase.EliminarDocenteUseCase
import co.edu.ub.annaaula.domain.usercase.ListarDocentesUseCase
import co.edu.ub.annaaula.domain.usercase.ObtenerDocenteUseCase
import co.edu.ub.annaaula.domain.usercase.ListarEscuelasUseCase
import co.edu.ub.annaaula.domain.usercase.ListarGruposUseCase
import co.edu.ub.annaaula.domain.usercase.ListarTareasUseCase
import co.edu.ub.annaaula.ui.state.CampoForm
import co.edu.ub.annaaula.ui.state.Opcion
import co.edu.ub.annaaula.ui.state.SeccionRelacionada
import co.edu.ub.annaaula.ui.state.TipoCampo
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DocentesViewModel @Inject constructor(
    private val listarDocentes: ListarDocentesUseCase,
    private val obtenerDocente: ObtenerDocenteUseCase,
    private val crearDocente: CrearDocenteUseCase,
    private val actualizarDocente: ActualizarDocenteUseCase,
    private val eliminarDocente: EliminarDocenteUseCase,
    private val listarEscuelas: ListarEscuelasUseCase,
    private val listarGrupos: ListarGruposUseCase,
    private val listarTareas: ListarTareasUseCase
) : CrudViewModel<Docente>() {

    override val campos = listOf(
        CampoForm("nombre", "Nombre", TipoCampo.TEXTO, requerido = true),
        CampoForm("documento", "Documento", TipoCampo.TEXTO, requerido = true),
        CampoForm("telefono", "Teléfono", TipoCampo.TEXTO),
        CampoForm("especialidad", "Especialidad", TipoCampo.TEXTO),
        CampoForm("escuelaId", "Escuela", TipoCampo.FK, requerido = true)
    )

    override suspend fun listar(busqueda: String) =
        listarDocentes(if (busqueda.isBlank()) emptyMap() else mapOf("q" to busqueda))

    override suspend fun obtener(id: Int) = obtenerDocente(id)

    override suspend fun crear(valores: Map<String, String>) = crearDocente(aInput(valores))

    override suspend fun actualizar(id: Int, valores: Map<String, String>) = actualizarDocente(id, aInput(valores))

    override suspend fun eliminarRegistro(id: Int) = eliminarDocente(id)

    private fun aInput(valores: Map<String, String>) = DocenteInput(
        nombre = valores.texto("nombre"),
        documento = valores.texto("documento"),
        telefono = valores.textoONulo("telefono"),
        especialidad = valores.textoONulo("especialidad"),
        escuelaId = valores.entero("escuelaId")
    )

    override fun idDe(item: Docente) = item.id
    override fun resumen(item: Docente) = item.resumen()
    override fun tituloDe(item: Docente) = item.nombre

    override fun filas(item: Docente) = listOf(
        "Nombre" to item.nombre,
        "Documento" to item.documento,
        "Teléfono" to item.telefono.orEmpty(),
        "Especialidad" to item.especialidad.orEmpty(),
        "Escuela" to item.escuelaNombre.orEmpty(),
        "Creado" to item.creadoEn.soloFecha(),
        "Actualizado" to item.actualizadoEn.soloFecha()
    )

    override fun valoresDe(item: Docente) = mapOf(
        "nombre" to item.nombre,
        "documento" to item.documento,
        "telefono" to item.telefono.orEmpty(),
        "especialidad" to item.especialidad.orEmpty(),
        "escuelaId" to item.escuelaId.toString()
    )

    override suspend fun opcionesFormulario() = mapOf(
        "escuelaId" to listarEscuelas().map { Opcion(it.id, it.nombre) }
    )

    override suspend fun relacionados(id: Int) = listOf(
        SeccionRelacionada("Grupos", "grupos", listarGrupos(mapOf("docenteId" to id.toString())).map { it.resumen() }),
        SeccionRelacionada("Tareas", "tareas", listarTareas(mapOf("docenteId" to id.toString())).map { it.resumen() })
    )
}
