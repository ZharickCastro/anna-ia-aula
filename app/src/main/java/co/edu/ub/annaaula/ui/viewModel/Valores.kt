package co.edu.ub.annaaula.ui.viewModel


fun Map<String, String>.texto(clave: String): String = this[clave]?.trim().orEmpty()

fun Map<String, String>.textoONulo(clave: String): String? = texto(clave).ifEmpty { null }

fun Map<String, String>.entero(clave: String): Int = texto(clave).toInt()

fun Map<String, String>.enteroONulo(clave: String): Int? = texto(clave).toIntOrNull()

fun Map<String, String>.decimalONulo(clave: String): Double? = texto(clave).replace(',', '.').toDoubleOrNull()

fun Double.sinCeros(): String = if (this % 1.0 == 0.0) toLong().toString() else toString()

fun String.soloFecha(): String = take(10)
