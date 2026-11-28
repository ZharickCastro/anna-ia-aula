package co.edu.ub.annaaula.modulos.tareas.ui

import co.edu.ub.annaaula.core.domain.CampoForm
import co.edu.ub.annaaula.core.domain.Opcion
import co.edu.ub.annaaula.core.domain.TipoCampo
import co.edu.ub.annaaula.core.domain.decimalONulo
import co.edu.ub.annaaula.core.domain.entero
import co.edu.ub.annaaula.core.domain.sinCeros
import co.edu.ub.annaaula.core.domain.soloFecha
import co.edu.ub.annaaula.core.domain.texto
import co.edu.ub.annaaula.core.domain.textoONulo
import co.edu.ub.annaaula.core.ui.CrudViewModel
import co.edu.ub.annaaula.modulos.docentes.domain.usecase.ListarDocentesUseCase
import co.edu.ub.annaaula.modulos.estudiantes.domain.usecase.ListarEstudiantesUseCase
import co.edu.ub.annaaula.modulos.materias.domain.usecase.ListarMateriasUseCase
import co.edu.ub.annaaula.modulos.tareas.domain.model.Tarea
import co.edu.ub.annaaula.modulos.tareas.domain.model.TareaInput
import co.edu.ub.annaaula.modulos.tareas.domain.model.resumen
import co.edu.ub.annaaula.modulos.tareas.domain.usecase.ActualizarTareaUseCase
import co.edu.ub.annaaula.modulos.tareas.domain.usecase.CrearTareaUseCase
import co.edu.ub.annaaula.modulos.tareas.domain.usecase.EliminarTareaUseCase
import co.edu.ub.annaaula.modulos.tareas.domain.usecase.ListarTareasUseCase
import co.edu.ub.annaaula.modulos.tareas.domain.usecase.ObtenerTareaUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/** Módulo Tareas: CRUD completo contra /api/v1/tareas. */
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

    // Selectores: registros reales de los otros módulos.
    override suspend fun opcionesFormulario() = mapOf(
        "estudianteId" to listarEstudiantes().map { Opcion(it.id, it.nombre) },
        "materiaId" to listarMaterias().map { Opcion(it.id, it.nombre) },
        "docenteId" to listarDocentes().map { Opcion(it.id, it.nombre) }
    )
}
