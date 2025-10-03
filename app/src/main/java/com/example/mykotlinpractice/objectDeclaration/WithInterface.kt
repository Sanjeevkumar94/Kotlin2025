package com.example.mykotlinpractice.objectDeclaration



fun main(){
    var interfaceObject = object :Cloneable {
        override fun display() {
            println("Display")
        }
    }
    interfaceObject.display()
}


interface Cloneable{
    fun display()

}