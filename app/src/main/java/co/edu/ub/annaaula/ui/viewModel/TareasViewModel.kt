package co.edu.ub.annaaula.ui.viewModel

import co.edu.ub.annaaula.domain.model.Tarea
import co.edu.ub.annaaula.domain.model.TareaInput
import co.edu.ub.annaaula.domain.usercase.ListarDocentesUseCase
import co.edu.ub.annaaula.domain.usercase.ListarEstudiantesUseCase
import co.edu.ub.annaaula.domain.usercase.ListarMateriasUseCase
import co.edu.ub.annaaula.domain.usercase.ActualizarTareaUseCase
import co.edu.ub.annaaula.domain.usercase.CrearTareaUseCase
import co.edu.ub.annaaula.domain.usercase.EliminarTareaUseCase
import co.edu.ub.annaaula.domain.usercase.ListarTareasUseCase
import co.edu.ub.annaaula.domain.usercase.ObtenerTareaUseCase
import co.edu.ub.annaaula.ui.state.CampoForm
import co.edu.ub.annaaula.ui.state.Opcion
import co.edu.ub.annaaula.ui.state.TipoCampo
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class TareasViewModel @Inject constructor(
    private val listarTareas: ListarTareasUseCase,
    private val obtenerTarea: ObtenerTareaUseCase,
    private val crearTarea: CrearTareaUseCase,
    private val actualizarTarea: ActualizarTareaUseCase,
    private val eliminarTarea: EliminarTareaUseCase,
    private val listarEstudiantes: ListarEstudiantesUseCase,
    private val listarMaterias: ListarMateriasUseCase,
    private val listarDocentes: ListarDocentesUseCase
) : CrudViewModel<Tarea>() {

    override val campos = listOf(
        CampoForm("titulo", "Título", TipoCampo.TEXTO, requerido = true),
        CampoForm("descripcion", "Descripción", TipoCampo.TEXTO_LARGO),
        CampoForm("fechaEntrega", "Fecha de entrega", TipoCampo.FECHA, requerido = true, ayuda = "AAAA-MM-DD, ej. 2026-12-05"),
        CampoForm("estado", "Estado", TipoCampo.OPCION, requerido = true, opciones = listOf("Pendiente", "Entregada", "Revisada")),
        CampoForm("nota", "Nota (0 a 5)", TipoCampo.DECIMAL),
        CampoForm("estudianteId", "Estudiante", TipoCampo.FK, requerido = true),
        CampoForm("materiaId", "Materia", TipoCampo.FK, requerido = true),
        CampoForm("docenteId", "Docente", TipoCampo.FK, requerido = true)
    )

    override suspend fun listar(busqueda: String) =
        listarTareas(if (busqueda.isBlank()) emptyMap() else mapOf("q" to busqueda))

    override suspend fun obtener(id: Int) = obtenerTarea(id)

    override suspend fun crear(valores: Map<String, String>) = crearTarea(aInput(valores))

    override suspend fun actualizar(id: Int, valores: Map<String, String>) = actualizarTarea(id, aInput(valores))

    override suspend fun eliminarRegistro(id: Int) = eliminarTarea(id)

    private fun aInput(valores: Map<String, String>) = TareaInput(
        titulo = valores.texto("titulo"),
        descripcion = valores.textoONulo("descripcion"),
        fechaEntrega = valores.texto("fechaEntrega"),
        estado = valores.texto("estado"),
        nota = valores.decimalONulo("nota"),
        estudianteId = valores.entero("estudianteId"),
        materiaId = valores.entero("materiaId"),
        docenteId = valores.entero("docenteId")
    )

    override fun idDe(item: Tarea) = item.id
    override fun resumen(item: Tarea) = item.resumen()
    override fun tituloDe(item: Tarea) = item.titulo

    override fun filas(item: Tarea) = listOf(
        "Título" to item.titulo,
        "Descripción" to item.descripcion.orEmpty(),
        "Fecha de entrega" to item.fechaEntrega,
        "Estado" to item.estado,
        "Nota (0 a 5)" to item.nota?.sinCeros().orEmpty(),
        "Estudiante" to item.estudianteNombre.orEmpty(),
        "Materia" to item.materiaNombre.orEmpty(),
        "Docente" to item.docenteNombre.orEmpty(),
        "Creado" to item.creadoEn.soloFecha(),
        "Actualizado" to item.actualizadoEn.soloFecha()
    )

    override fun valoresDe(item: Tarea) = mapOf(
        "titulo" to item.titulo,
        "descripcion" to item.descripcion.orEmpty(),
        "fechaEntrega" to item.fechaEntrega,
        "estado" to item.estado,
        "nota" to item.nota?.sinCeros().orEmpty(),
        "estudianteId" to item.estudianteId.toString(),
        "materiaId" to item.materiaId.toString(),
        "docenteId" to item.docenteId.toString()
    )

    override fun valoresIniciales() = mapOf(
        "estado" to "Pendiente"
    )

    override suspend fun opcionesFormulario() = mapOf(
        "estudianteId" to listarEstudiantes().map { Opcion(it.id, it.nombre) },
        "materiaId" to listarMaterias().map { Opcion(it.id, it.nombre) },
        "docenteId" to listarDocentes().map { Opcion(it.id, it.nombre) }
    )
}
