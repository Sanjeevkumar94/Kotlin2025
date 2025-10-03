package com.example.mykotlinpractice.objectDeclaration

fun main(){

    var pooja = object :Pooja("pooja"){
        override fun displayName() {
            super.displayName()
        }
    }

    pooja.displayName()

}

open class Pooja(var name:String) {

    open fun displayName(){
        println(name)
    }

}