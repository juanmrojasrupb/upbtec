package com.upb.tec.semana2

class UsuarioN(
    var nombre: String,
    var apellido: String,
    var edad: Int = 0,
)

fun miFuncion(usuario: UsuarioN): String {
    return "${usuario.nombre} ${usuario.apellido}"
}
fun main() {
    var name : String? = "Juan"

    // let
    name?.let {
        println(it)
    }

    if ( name != null ) {
        println(name)
    }

    // run
    val usuario1 = UsuarioN("Juan", "Rojas")
    val usuario2 = UsuarioN("Juan", "Rojas")

    val nombreCompleto: String = usuario1.run { // no existe la variable it, en cambio usa el this
        "$nombre $apellido"
    }
    val nombreArray: CharArray = usuario2.run {
        "$nombre $apellido".toCharArray()
    }
    println(nombreCompleto)

    // apply
    val usuario3 = UsuarioN("Juan", "Rojas")
    println(usuario3)// Usuario(nombre = "Juan", apellido="Rojas", edad=0)
    usuario3.apply {
        edad = 40
    }
    println(usuario3)// Usuario(nombre = "Juan", apellido="Rojas", edad=40)

    // also
    usuario3.also {
        // guardar logs
        println("Juan estuvo aqui $usuario3")
    }


    val name2: String = "Juan"
    println(name2.length)
    println("Hola")
    println(name2.uppercase())

    // with
    with(name2) {//this
        println(length)
        println(uppercase())
    }

}