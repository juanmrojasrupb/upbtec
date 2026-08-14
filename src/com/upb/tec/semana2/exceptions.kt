package com.upb.tec.semana2

fun main() {
    // error en tiempo de codificacion
    println("Ingrese un texto:")
    val nombre : String? = readLine()
    var numero: Int? = 0

    // errores en tiempo de compilacion
    // solo ocurren cuando la aplicacion esta compilando


    // errores en tiempo de ejecucion
    try {
        numero = nombre?.toInt()
    } catch (e: Exception) {
        println("Error general: ${e.message}")
        numero = -1
    } finally {
        println("Fin con numero: $numero")
    }




}