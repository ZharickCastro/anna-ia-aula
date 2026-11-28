package co.edu.ub.annaaula.modulos.grupos.ui

import co.edu.ub.annaaula.core.domain.CampoForm
import co.edu.ub.annaaula.core.domain.Opcion
import co.edu.ub.annaaula.core.domain.SeccionRelacionada
import co.edu.ub.annaaula.core.domain.TipoCampo
import co.edu.ub.annaaula.core.domain.entero
import co.edu.ub.annaaula.core.domain.soloFecha
import co.edu.ub.annaaula.core.domain.texto
import co.edu.ub.annaaula.core.ui.CrudViewModel
import co.edu.ub.annaaula.modulos.docentes.domain.usecase.ListarDocentesUseCase
import co.edu.ub.annaaula.modulos.escuelas.domain.usecase.ListarEscuelasUseCase
import co.edu.ub.annaaula.modulos.estudiantes.domain.model.resumen
import co.edu.ub.annaaula.modulos.estudiantes.domain.usecase.ListarEstudiantesUseCase
import co.edu.ub.annaaula.modulos.grupos.domain.model.Grupo
import co.edu.ub.annaaula.modulos.grupos.domain.model.GrupoInput
import co.edu.ub.annaaula.modulos.grupos.domain.model.resumen
import co.edu.ub.annaaula.modulos.grupos.domain.usecase.ActualizarGrupoUseCase
import co.edu.ub.annaaula.modulos.grupos.domain.usecase.CrearGrupoUseCase
import co.edu.ub.annaaula.modulos.grupos.domain.usecase.EliminarGrupoUseCase
import co.edu.ub.annaaula.modulos.grupos.domain.usecase.ListarGruposUseCase
import co.edu.ub.annaaula.modulos.grupos.domain.usecase.ObtenerGrupoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/** Módulo Grupos: CRUD completo contra /api/v1/grupos. */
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

    override val campos = listOf(
        CampoForm("nombre", "Grupo", TipoCampo.TEXTO, requerido = true),
        CampoForm("jornada", "Jornada", TipoCampo.OPCION, requerido = true, opciones = listOf("Mañana", "Tarde", "Única")),
        CampoForm("anio", "Año", TipoCampo.ENTERO, requerido = true),
        CampoForm("escuelaId", "Escuela", TipoCampo.FK, requerido = true),
        CampoForm("docenteId", "Director de grupo", TipoCampo.FK, requerido = true)
    )

    override suspend fun listar(busqueda: String) =
        listarGrupos(if (busqueda.isBlank()) emptyMap() else mapOf("q" to busqueda))

    override suspend fun obtener(id: Int) = obtenerGrupo(id)

    override suspend fun crear(valores: Map<String, String>) = crearGrupo(aInput(valores))

    override suspend fun actualizar(id: Int, valores: Map<String, String>) = actualizarGrupo(id, aInput(valores))

    override suspend fun eliminarRegistro(id: Int) = eliminarGrupo(id)

    private fun aInput(valores: Map<String, String>) = GrupoInput(
        nombre = valores.texto("nombre"),
        jornada = valores.texto("jornada"),
        anio = valores.entero("anio"),
        escuelaId = valores.entero("escuelaId"),
        docenteId = valores.entero("docenteId")
    )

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
    override suspend fun opcionesFormulario() = mapOf(
        "escuelaId" to listarEscuelas().map { Opcion(it.id, it.nombre) },
        "docenteId" to listarDocentes().map { Opcion(it.id, it.nombre) }
    )

    // Lo que depende de este registro (por eso el servidor no deja borrarlo mientras exista).
    override suspend fun relacionados(id: Int) = listOf(
        SeccionRelacionada("Estudiantes", "estudiantes", listarEstudiantes(mapOf("grupoId" to id.toString())).map { it.resumen() })
    )
}
