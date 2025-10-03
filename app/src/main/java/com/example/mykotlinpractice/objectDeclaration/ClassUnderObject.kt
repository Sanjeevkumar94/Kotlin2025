package com.example.mykotlinpractice.objectDeclaration

class ClassUnderObject {
    object MyObject{
        var i=0
        fun display(){
            println(++i)
        }
    }
}



fun main(){
    val firsObject = ClassUnderObject.MyObject
    firsObject.display()

    val firsObject2 = ClassUnderObject.MyObject
    firsObject2.display()

}



