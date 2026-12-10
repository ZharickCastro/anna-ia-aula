package co.edu.ub.annaaula.ui.viewModel

import co.edu.ub.annaaula.domain.model.Estudiante
import co.edu.ub.annaaula.domain.model.EstudianteInput
import co.edu.ub.annaaula.domain.usercase.ListarConsultasUseCase
import co.edu.ub.annaaula.domain.usercase.ActualizarEstudianteUseCase
import co.edu.ub.annaaula.domain.usercase.CrearEstudianteUseCase
import co.edu.ub.annaaula.domain.usercase.EliminarEstudianteUseCase
import co.edu.ub.annaaula.domain.usercase.ListarEstudiantesUseCase
import co.edu.ub.annaaula.domain.usercase.ObtenerEstudianteUseCase
import co.edu.ub.annaaula.domain.usercase.ListarGruposUseCase
import co.edu.ub.annaaula.domain.usercase.ListarTareasUseCase
import co.edu.ub.annaaula.ui.state.CampoForm
import co.edu.ub.annaaula.ui.state.Opcion
import co.edu.ub.annaaula.ui.state.SeccionRelacionada
import co.edu.ub.annaaula.ui.state.TipoCampo
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class EstudiantesViewModel @Inject constructor(
    private val listarEstudiantes: ListarEstudiantesUseCase,
    private val obtenerEstudiante: ObtenerEstudianteUseCase,
    private val crearEstudiante: CrearEstudianteUseCase,
    private val actualizarEstudiante: ActualizarEstudianteUseCase,
    private val eliminarEstudiante: EliminarEstudianteUseCase,
    private val listarGrupos: ListarGruposUseCase,
    private val listarTareas: ListarTareasUseCase,
    private val listarConsultas: ListarConsultasUseCase
) : CrudViewModel<Estudiante>() {

    override val campos = listOf(
        CampoForm("nombre", "Nombre", TipoCampo.TEXTO, requerido = true),
        CampoForm("documento", "Documento", TipoCampo.TEXTO, requerido = true),
        CampoForm("fechaNacimiento", "Fecha de nacimiento", TipoCampo.FECHA, ayuda = "AAAA-MM-DD, ej. 2026-12-05"),
        CampoForm("acudiente", "Acudiente", TipoCampo.TEXTO),
        CampoForm("grupoId", "Grupo", TipoCampo.FK, requerido = true)
    )

    override suspend fun listar(busqueda: String) =
        listarEstudiantes(if (busqueda.isBlank()) emptyMap() else mapOf("q" to busqueda))

    override suspend fun obtener(id: Int) = obtenerEstudiante(id)

    override suspend fun crear(valores: Map<String, String>) = crearEstudiante(aInput(valores))

    override suspend fun actualizar(id: Int, valores: Map<String, String>) = actualizarEstudiante(id, aInput(valores))

    override suspend fun eliminarRegistro(id: Int) = eliminarEstudiante(id)

    private fun aInput(valores: Map<String, String>) = EstudianteInput(
        nombre = valores.texto("nombre"),
        documento = valores.texto("documento"),
        fechaNacimiento = valores.textoONulo("fechaNacimiento"),
        acudiente = valores.textoONulo("acudiente"),
        grupoId = valores.entero("grupoId")
    )

    override fun idDe(item: Estudiante) = item.id
    override fun resumen(item: Estudiante) = item.resumen()
    override fun tituloDe(item: Estudiante) = item.nombre

    override fun filas(item: Estudiante) = listOf(
        "Nombre" to item.nombre,
        "Documento" to item.documento,
        "Fecha de nacimiento" to item.fechaNacimiento.orEmpty(),
        "Acudiente" to item.acudiente.orEmpty(),
        "Grupo" to item.grupoNombre.orEmpty(),
        "Creado" to item.creadoEn.soloFecha(),
        "Actualizado" to item.actualizadoEn.soloFecha()
    )

    override fun valoresDe(item: Estudiante) = mapOf(
        "nombre" to item.nombre,
        "documento" to item.documento,
        "fechaNacimiento" to item.fechaNacimiento.orEmpty(),
        "acudiente" to item.acudiente.orEmpty(),
        "grupoId" to item.grupoId.toString()
    )

    override suspend fun opcionesFormulario() = mapOf(
        "grupoId" to listarGrupos().map { Opcion(it.id, it.nombre) }
    )

    override suspend fun relacionados(id: Int) = listOf(
        SeccionRelacionada("Tareas", "tareas", listarTareas(mapOf("estudianteId" to id.toString())).map { it.resumen() }),
        SeccionRelacionada("Consultas a Anna", "consultas", listarConsultas(mapOf("estudianteId" to id.toString())).map { it.resumen() })
    )
}
