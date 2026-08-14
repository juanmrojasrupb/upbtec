package com.upb.tec.semana2

data class Estudiante(
    val nombre: String,
    val edad: Int,
    val notas: List<Double>,
) {
    val promedio = "%.2f".format(calcularPromedio())

    fun calcularPromedio(): Double {
        return notas.average()
    }
}

fun List<Estudiante>.imprimirResultado(verbo: String) {
    this.forEach {
        println("${it.nombre} $verbo con ${it.promedio}")
    }
}

private fun estudiantesAprobados(estudiantes: List<Estudiante>)
: List<Estudiante> {
    return estudiantes.filter {
        it.calcularPromedio() >= 3.0
    }
}

private fun analizarEstudiantes(
    estudiantes: List<Estudiante>,
    criterio: (Estudiante) -> Boolean
): List<Estudiante> {
    return estudiantes.filter { criterio(it) }
}

fun main() {
    val estudiantes = listOf(
        Estudiante("Juan", 40, listOf(1.2, 2.3, 3.4, 5.0)),
        Estudiante("Carlos", 22, listOf(1.2, 2.3, 3.4)),
        Estudiante("Pierre", 30, listOf(1.2, 2.3, 3.4)),
        Estudiante("Laura", 31, listOf(1.2, 2.3, 3.4)),
    )

    estudiantes.forEach { estudiante ->
        println("El promedio de ${estudiante.nombre} es de ${estudiante.promedio}")
    }
    println("-----------------------------------")

    println("Estudiantes aprobados:")
    estudiantesAprobados(estudiantes).imprimirResultado("aprobó")
    println("-----------------------------------")

    println("Estudiantes reprobados:")
    analizarEstudiantes(estudiantes) { estudiante ->
        estudiante.calcularPromedio() < 3.0
    }.imprimirResultado("reprobó")
    println("-----------------------------------")

    println("Estudiantes destacados:")
    analizarEstudiantes(estudiantes) { estudiante ->
        estudiante.calcularPromedio() > 4.5
    }.imprimirResultado("destacó")
}