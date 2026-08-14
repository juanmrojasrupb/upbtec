package com.upb.tec.semana2

fun main() {
    var name: String? = "Juan"

    // safe call
    println(name?.length) // retona null o la longitud del texto
    name = null
    println(name?.length) // retona null o la longitud del texto

    // elvis
    var notNullName: String = name ?: "Juan"
    println(notNullName)
    println(name?.length ?: -1)

    // not null assertion
    println(name!!.length)
    println("Hola mundo")
}