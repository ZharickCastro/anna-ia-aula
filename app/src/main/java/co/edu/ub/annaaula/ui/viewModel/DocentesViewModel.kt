package co.edu.ub.annaaula.ui.viewModel

import co.edu.ub.annaaula.domain.model.Docente
import co.edu.ub.annaaula.domain.model.DocenteInput
import co.edu.ub.annaaula.domain.usecase.docentes.ActualizarDocenteUseCase
import co.edu.ub.annaaula.domain.usecase.docentes.CrearDocenteUseCase
import co.edu.ub.annaaula.domain.usecase.docentes.EliminarDocenteUseCase
import co.edu.ub.annaaula.domain.usecase.docentes.ListarDocentesUseCase
import co.edu.ub.annaaula.domain.usecase.docentes.ObtenerDocenteUseCase
import co.edu.ub.annaaula.domain.usecase.escuelas.ListarEscuelasUseCase
import co.edu.ub.annaaula.domain.usecase.grupos.ListarGruposUseCase
import co.edu.ub.annaaula.domain.usecase.tareas.ListarTareasUseCase
import co.edu.ub.annaaula.state.CampoForm
import co.edu.ub.annaaula.state.Opcion
import co.edu.ub.annaaula.state.SeccionRelacionada
import co.edu.ub.annaaula.state.TipoCampo
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel del módulo Docentes: CRUD completo contra /api/v1/docentes.
 * Hereda de CrudViewModel (la lógica común de cargar, buscar, guardar y eliminar)
 * y aquí solo se dice lo propio de este módulo.
 */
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

    // 1) Campos del formulario de crear / editar (qué se pide y de qué tipo).
    override val campos = listOf(
        CampoForm("nombre", "Nombre", TipoCampo.TEXTO, requerido = true),
        CampoForm("documento", "Documento", TipoCampo.TEXTO, requerido = true),
        CampoForm("telefono", "Teléfono", TipoCampo.TEXTO),
        CampoForm("especialidad", "Especialidad", TipoCampo.TEXTO),
        CampoForm("escuelaId", "Escuela", TipoCampo.FK, requerido = true)
    )

    // 2) Las 5 operaciones CRUD: cada una llama a su caso de uso (y este a la API).
    override suspend fun listar(busqueda: String) =
        listarDocentes(if (busqueda.isBlank()) emptyMap() else mapOf("q" to busqueda))

    override suspend fun obtener(id: Int) = obtenerDocente(id)

    override suspend fun crear(valores: Map<String, String>) = crearDocente(aInput(valores))

    override suspend fun actualizar(id: Int, valores: Map<String, String>) = actualizarDocente(id, aInput(valores))

    override suspend fun eliminarRegistro(id: Int) = eliminarDocente(id)

    // 3) Pasa lo escrito en el formulario (texto) al modelo que se envía al servidor.
    private fun aInput(valores: Map<String, String>) = DocenteInput(
        nombre = valores.texto("nombre"),
        documento = valores.texto("documento"),
        telefono = valores.textoONulo("telefono"),
        especialidad = valores.textoONulo("especialidad"),
        escuelaId = valores.entero("escuelaId")
    )

    // 4) Cómo se muestra un registro: en la lista, en el título y en las filas del detalle.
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

    // 5) Al editar: llena el formulario con los datos que ya tiene el registro.
    override fun valoresDe(item: Docente) = mapOf(
        "nombre" to item.nombre,
        "documento" to item.documento,
        "telefono" to item.telefono.orEmpty(),
        "especialidad" to item.especialidad.orEmpty(),
        "escuelaId" to item.escuelaId.toString()
    )

    // Selectores: registros reales de los otros módulos.
    // 6) Opciones de los selectores de llave foránea, leídas de los otros módulos.
    override suspend fun opcionesFormulario() = mapOf(
        "escuelaId" to listarEscuelas().map { Opcion(it.id, it.nombre) }
    )

    // Lo que depende de este registro (por eso el servidor no deja borrarlo mientras exista).
    override suspend fun relacionados(id: Int) = listOf(
        SeccionRelacionada("Grupos", "grupos", listarGrupos(mapOf("docenteId" to id.toString())).map { it.resumen() }),
        SeccionRelacionada("Tareas", "tareas", listarTareas(mapOf("docenteId" to id.toString())).map { it.resumen() })
    )
}
