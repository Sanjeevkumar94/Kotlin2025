package com.example.mykotlinpractice.objectDeclaration



class CompanionObject {
    companion object {
        fun display(){
            println("My Method")
        }

    }
}

fun main(){
    CompanionObject.display()
}

