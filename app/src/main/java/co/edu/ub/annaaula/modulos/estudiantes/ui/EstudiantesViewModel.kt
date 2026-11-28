package co.edu.ub.annaaula.modulos.estudiantes.ui

import co.edu.ub.annaaula.core.domain.CampoForm
import co.edu.ub.annaaula.core.domain.Opcion
import co.edu.ub.annaaula.core.domain.SeccionRelacionada
import co.edu.ub.annaaula.core.domain.TipoCampo
import co.edu.ub.annaaula.core.domain.entero
import co.edu.ub.annaaula.core.domain.soloFecha
import co.edu.ub.annaaula.core.domain.texto
import co.edu.ub.annaaula.core.domain.textoONulo
import co.edu.ub.annaaula.core.ui.CrudViewModel
import co.edu.ub.annaaula.modulos.consultas.domain.model.resumen
import co.edu.ub.annaaula.modulos.consultas.domain.usecase.ListarConsultasUseCase
import co.edu.ub.annaaula.modulos.estudiantes.domain.model.Estudiante
import co.edu.ub.annaaula.modulos.estudiantes.domain.model.EstudianteInput
import co.edu.ub.annaaula.modulos.estudiantes.domain.model.resumen
import co.edu.ub.annaaula.modulos.estudiantes.domain.usecase.ActualizarEstudianteUseCase
import co.edu.ub.annaaula.modulos.estudiantes.domain.usecase.CrearEstudianteUseCase
import co.edu.ub.annaaula.modulos.estudiantes.domain.usecase.EliminarEstudianteUseCase
import co.edu.ub.annaaula.modulos.estudiantes.domain.usecase.ListarEstudiantesUseCase
import co.edu.ub.annaaula.modulos.estudiantes.domain.usecase.ObtenerEstudianteUseCase
import co.edu.ub.annaaula.modulos.grupos.domain.usecase.ListarGruposUseCase
import co.edu.ub.annaaula.modulos.tareas.domain.model.resumen
import co.edu.ub.annaaula.modulos.tareas.domain.usecase.ListarTareasUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/** Módulo Estudiantes: CRUD completo contra /api/v1/estudiantes. */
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

    // Selectores: registros reales de los otros módulos.
    override suspend fun opcionesFormulario() = mapOf(
        "grupoId" to listarGrupos().map { Opcion(it.id, it.nombre) }
    )

    // Lo que depende de este registro (por eso el servidor no deja borrarlo mientras exista).
    override suspend fun relacionados(id: Int) = listOf(
        SeccionRelacionada("Tareas", "tareas", listarTareas(mapOf("estudianteId" to id.toString())).map { it.resumen() }),
        SeccionRelacionada("Consultas a Anna", "consultas", listarConsultas(mapOf("estudianteId" to id.toString())).map { it.resumen() })
    )
}
