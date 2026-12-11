package co.edu.ub.annaaula.ui.viewModel

import androidx.annotation.DrawableRes
import co.edu.ub.annaaula.R

import co.edu.ub.annaaula.domain.model.Consulta
import co.edu.ub.annaaula.domain.model.Docente
import co.edu.ub.annaaula.domain.model.Escuela
import co.edu.ub.annaaula.domain.model.Estudiante
import co.edu.ub.annaaula.domain.model.Grupo
import co.edu.ub.annaaula.domain.model.Materia
import co.edu.ub.annaaula.domain.model.Tarea
import co.edu.ub.annaaula.ui.state.Resumen

// Cómo se muestra cada registro en las listas (título, subtítulo y etiqueta de color).

// Las consultas llevan la cara de Anna, porque es ella quien responde.
fun Consulta.resumen() = Resumen(
    id = id,
    titulo = pregunta,
    subtitulo = listOfNotNull(estudianteNombre, creadoEn.soloFecha()).joinToString(" · "),
    etiqueta = if (respuesta.isNullOrBlank()) "Sin respuesta" else "Respondida",
    imagen = R.drawable.anna_avatar
)

fun Docente.resumen() = Resumen(
    id = id,
    titulo = nombre,
    subtitulo = listOfNotNull(escuelaNombre, especialidad).joinToString(" · "),
    etiqueta = null
)

fun Escuela.resumen() = Resumen(
    id = id,
    titulo = nombre,
    subtitulo = listOfNotNull(municipio, rancheria).joinToString(" · "),
    etiqueta = null
)

fun Estudiante.resumen() = Resumen(
    id = id,
    titulo = nombre,
    subtitulo = listOfNotNull("Doc. $documento", grupoNombre?.let { "Grupo $it" }).joinToString(" · "),
    etiqueta = null
)

fun Grupo.resumen() = Resumen(
    id = id,
    titulo = nombre,
    subtitulo = listOfNotNull(escuelaNombre, "Jornada $jornada", anio.toString()).joinToString(" · "),
    etiqueta = null
)

fun Materia.resumen() = Resumen(
    id = id,
    titulo = nombre,
    subtitulo = descripcion.orEmpty(),
    etiqueta = null,
    imagen = imagenDeMateria(nombre)
)

/**
 * Ilustración según el nombre REAL de la materia guardado en el servidor.
 * Si la materia no tiene ilustración, la lista muestra su inicial en un círculo.
 */
@DrawableRes
fun imagenDeMateria(nombre: String): Int? {
    val n = nombre.lowercase()
    return when {
        "wayúu" in n || "wayuu" in n -> R.drawable.img_wayuu
        "matem" in n -> R.drawable.img_matematicas
        "cienc" in n || "natural" in n -> R.drawable.img_ciencias
        "histor" in n || "social" in n -> R.drawable.img_historia
        "geogr" in n -> R.drawable.img_geografia
        "lengua" in n || "literat" in n || "castellano" in n || "lectura" in n -> R.drawable.img_literatura
        else -> null
    }
}

fun Tarea.resumen() = Resumen(
    id = id,
    titulo = titulo,
    subtitulo = listOfNotNull(estudianteNombre, materiaNombre, "Entrega: $fechaEntrega").joinToString(" · "),
    etiqueta = estado
)
