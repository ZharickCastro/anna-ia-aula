package co.edu.ub.annaaula.ui.viewModel

import co.edu.ub.annaaula.domain.model.Grupo
import co.edu.ub.annaaula.domain.model.GrupoInput
import co.edu.ub.annaaula.domain.usecase.docentes.ListarDocentesUseCase
import co.edu.ub.annaaula.domain.usecase.escuelas.ListarEscuelasUseCase
import co.edu.ub.annaaula.domain.usecase.estudiantes.ListarEstudiantesUseCase
import co.edu.ub.annaaula.domain.usecase.grupos.ActualizarGrupoUseCase
import co.edu.ub.annaaula.domain.usecase.grupos.CrearGrupoUseCase
import co.edu.ub.annaaula.domain.usecase.grupos.EliminarGrupoUseCase
import co.edu.ub.annaaula.domain.usecase.grupos.ListarGruposUseCase
import co.edu.ub.annaaula.domain.usecase.grupos.ObtenerGrupoUseCase
import co.edu.ub.annaaula.state.CampoForm
import co.edu.ub.annaaula.state.Opcion
import co.edu.ub.annaaula.state.SeccionRelacionada
import co.edu.ub.annaaula.state.TipoCampo
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel del módulo Grupos: CRUD completo contra /api/v1/grupos.
 * Hereda de CrudViewModel (la lógica común de cargar, buscar, guardar y eliminar)
 * y aquí solo se dice lo propio de este módulo.
 */
@HiltViewModel
class GruposViewModel @Inject constructor(
    private val listarGrupos: ListarGruposUseCase,
    private val obtenerGrupo: ObtenerGrupoUseCase,
    private val crearGrupo: CrearGrupoUseCase,
    private val actualizarGrupo: ActualizarGrupoUseCase,
    private val eliminarGrupo: EliminarGrupoUseCase,
    private val listarEscuelas: ListarEscuelasUseCase,
    private val listarDocentes: ListarDocentesUseCase,
    private val listarEstudiantes: ListarEstudiantesUseCase
) : CrudViewModel<Grupo>() {

    // 1) Campos del formulario de crear / editar (qué se pide y de qué tipo).
    override val campos = listOf(
        CampoForm("nombre", "Grupo", TipoCampo.TEXTO, requerido = true),
        CampoForm("jornada", "Jornada", TipoCampo.OPCION, requerido = true, opciones = listOf("Mañana", "Tarde", "Única")),
        CampoForm("anio", "Año", TipoCampo.ENTERO, requerido = true),
        CampoForm("escuelaId", "Escuela", TipoCampo.FK, requerido = true),
        CampoForm("docenteId", "Director de grupo", TipoCampo.FK, requerido = true)
    )

    // 2) Las 5 operaciones CRUD: cada una llama a su caso de uso (y este a la API).
    override suspend fun listar(busqueda: String) =
        listarGrupos(if (busqueda.isBlank()) emptyMap() else mapOf("q" to busqueda))

    override suspend fun obtener(id: Int) = obtenerGrupo(id)

    override suspend fun crear(valores: Map<String, String>) = crearGrupo(aInput(valores))

    override suspend fun actualizar(id: Int, valores: Map<String, String>) = actualizarGrupo(id, aInput(valores))

    override suspend fun eliminarRegistro(id: Int) = eliminarGrupo(id)

    // 3) Pasa lo escrito en el formulario (texto) al modelo que se envía al servidor.
    private fun aInput(valores: Map<String, String>) = GrupoInput(
        nombre = valores.texto("nombre"),
        jornada = valores.texto("jornada"),
        anio = valores.entero("anio"),
        escuelaId = valores.entero("escuelaId"),
        docenteId = valores.entero("docenteId")
    )

    // 4) Cómo se muestra un registro: en la lista, en el título y en las filas del detalle.
    override fun idDe(item: Grupo) = item.id
    override fun resumen(item: Grupo) = item.resumen()
    override fun tituloDe(item: Grupo) = item.nombre

    override fun filas(item: Grupo) = listOf(
        "Grupo" to item.nombre,
        "Jornada" to item.jornada,
        "Año" to item.anio.toString(),
        "Escuela" to item.escuelaNombre.orEmpty(),
        "Director de grupo" to item.docenteNombre.orEmpty(),
        "Creado" to item.creadoEn.soloFecha(),
        "Actualizado" to item.actualizadoEn.soloFecha()
    )

    // 5) Al editar: llena el formulario con los datos que ya tiene el registro.
    override fun valoresDe(item: Grupo) = mapOf(
        "nombre" to item.nombre,
        "jornada" to item.jornada,
        "anio" to item.anio.toString(),
        "escuelaId" to item.escuelaId.toString(),
        "docenteId" to item.docenteId.toString()
    )

    override fun valoresIniciales() = mapOf(
        "anio" to java.util.Calendar.getInstance().get(java.util.Calendar.YEAR).toString(),
        "jornada" to "Mañana"
    )

    // Selectores: registros reales de los otros módulos.
    // 6) Opciones de los selectores de llave foránea, leídas de los otros módulos.
    override suspend fun opcionesFormulario() = mapOf(
        "escuelaId" to listarEscuelas().map { Opcion(it.id, it.nombre) },
        "docenteId" to listarDocentes().map { Opcion(it.id, it.nombre) }
    )

    // Lo que depende de este registro (por eso el servidor no deja borrarlo mientras exista).
    override suspend fun relacionados(id: Int) = listOf(
        SeccionRelacionada("Estudiantes", "estudiantes", listarEstudiantes(mapOf("grupoId" to id.toString())).map { it.resumen() })
    )
}
