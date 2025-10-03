package com.example.mykotlinpractice.objectDeclaration


fun main(){
    Student.display()
    Student.display()

}


object Student{
    var i:Int=0
    init {
        println("Init once time")
    }

    fun display(){
        i++
        println("I am Student $i")
    }
}