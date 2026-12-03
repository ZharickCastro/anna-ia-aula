package co.edu.ub.annaaula.ui.viewModel

// Ayudas para pasar los valores del formulario (texto) a los tipos del modelo.

fun Map<String, String>.texto(clave: String): String = this[clave]?.trim().orEmpty()

fun Map<String, String>.textoONulo(clave: String): String? = texto(clave).ifEmpty { null }

fun Map<String, String>.entero(clave: String): Int = texto(clave).toInt()

fun Map<String, String>.enteroONulo(clave: String): Int? = texto(clave).toIntOrNull()

fun Map<String, String>.decimalONulo(clave: String): Double? = texto(clave).replace(',', '.').toDoubleOrNull()

/** Número sin ".0" cuando es entero: 4.0 -> "4", 4.5 -> "4.5". */
fun Double.sinCeros(): String = if (this % 1.0 == 0.0) toLong().toString() else toString()

/** "2026-12-05 14:30:00" -> "2026-12-05". */
fun String.soloFecha(): String = take(10)
