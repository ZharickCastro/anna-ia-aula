package co.edu.ub.annaaula.ui.viewModel

import co.edu.ub.annaaula.domain.model.Estudiante
import co.edu.ub.annaaula.domain.model.EstudianteInput
import co.edu.ub.annaaula.domain.usecase.consultas.ListarConsultasUseCase
import co.edu.ub.annaaula.domain.usecase.estudiantes.ActualizarEstudianteUseCase
import co.edu.ub.annaaula.domain.usecase.estudiantes.CrearEstudianteUseCase
import co.edu.ub.annaaula.domain.usecase.estudiantes.EliminarEstudianteUseCase
import co.edu.ub.annaaula.domain.usecase.estudiantes.ListarEstudiantesUseCase
import co.edu.ub.annaaula.domain.usecase.estudiantes.ObtenerEstudianteUseCase
import co.edu.ub.annaaula.domain.usecase.grupos.ListarGruposUseCase
import co.edu.ub.annaaula.domain.usecase.tareas.ListarTareasUseCase
import co.edu.ub.annaaula.state.CampoForm
import co.edu.ub.annaaula.state.Opcion
import co.edu.ub.annaaula.state.SeccionRelacionada
import co.edu.ub.annaaula.state.TipoCampo
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel del módulo Estudiantes: CRUD completo contra /api/v1/estudiantes.
 * Hereda de CrudViewModel (la lógica común de cargar, buscar, guardar y eliminar)
 * y aquí solo se dice lo propio de este módulo.
 */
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

    // 1) Campos del formulario de crear / editar (qué se pide y de qué tipo).
    override val campos = listOf(
        CampoForm("nombre", "Nombre", TipoCampo.TEXTO, requerido = true),
        CampoForm("documento", "Documento", TipoCampo.TEXTO, requerido = true),
        CampoForm("fechaNacimiento", "Fecha de nacimiento", TipoCampo.FECHA, ayuda = "AAAA-MM-DD, ej. 2026-12-05"),
        CampoForm("acudiente", "Acudiente", TipoCampo.TEXTO),
        CampoForm("grupoId", "Grupo", TipoCampo.FK, requerido = true)
    )

    // 2) Las 5 operaciones CRUD: cada una llama a su caso de uso (y este a la API).
    override suspend fun listar(busqueda: String) =
        listarEstudiantes(if (busqueda.isBlank()) emptyMap() else mapOf("q" to busqueda))

    override suspend fun obtener(id: Int) = obtenerEstudiante(id)

    override suspend fun crear(valores: Map<String, String>) = crearEstudiante(aInput(valores))

    override suspend fun actualizar(id: Int, valores: Map<String, String>) = actualizarEstudiante(id, aInput(valores))

    override suspend fun eliminarRegistro(id: Int) = eliminarEstudiante(id)

    // 3) Pasa lo escrito en el formulario (texto) al modelo que se envía al servidor.
    private fun aInput(valores: Map<String, String>) = EstudianteInput(
        nombre = valores.texto("nombre"),
        documento = valores.texto("documento"),
        fechaNacimiento = valores.textoONulo("fechaNacimiento"),
        acudiente = valores.textoONulo("acudiente"),
        grupoId = valores.entero("grupoId")
    )

    // 4) Cómo se muestra un registro: en la lista, en el título y en las filas del detalle.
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

    // 5) Al editar: llena el formulario con los datos que ya tiene el registro.
    override fun valoresDe(item: Estudiante) = mapOf(
        "nombre" to item.nombre,
        "documento" to item.documento,
        "fechaNacimiento" to item.fechaNacimiento.orEmpty(),
        "acudiente" to item.acudiente.orEmpty(),
        "grupoId" to item.grupoId.toString()
    )

    // Selectores: registros reales de los otros módulos.
    // 6) Opciones de los selectores de llave foránea, leídas de los otros módulos.
    override suspend fun opcionesFormulario() = mapOf(
        "grupoId" to listarGrupos().map { Opcion(it.id, it.nombre) }
    )

    // Lo que depende de este registro (por eso el servidor no deja borrarlo mientras exista).
    override suspend fun relacionados(id: Int) = listOf(
        SeccionRelacionada("Tareas", "tareas", listarTareas(mapOf("estudianteId" to id.toString())).map { it.resumen() }),
        SeccionRelacionada("Consultas a Anna", "consultas", listarConsultas(mapOf("estudianteId" to id.toString())).map { it.resumen() })
    )
}
