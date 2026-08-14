package com.upb.tec.semana2

fun <T> obtenerPrimerElemento(lista: List<T>): T {
    return lista.first()
}

fun <T> mifuncion(elemento: T): T {
    return elemento
}

fun main() {
    val nombres = listOf("Juan", "Manuel")
    val numeros = listOf(1,2,3,4,5)
    val motos = listOf(
        Moto(null, null),
        Moto(null, null),
    )

    val primerNombre = obtenerPrimerElemento(nombres)
    val primerNumero = obtenerPrimerElemento(numeros)
    val primerMoto = obtenerPrimerElemento(motos)
}