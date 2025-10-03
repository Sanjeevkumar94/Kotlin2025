package com.example.mykotlinpractice.abstraction

 abstract class Abstraction {
    abstract fun show()
    fun display(){
        println("Display value")
    }
}

class Demo : Abstraction(){
    override fun show() {
        println("Show value")
    }
    fun demoCode(){
        println("Demo Code")
    }
}

fun main(){
    val abstraction:Abstraction = Demo()
    abstraction.show()
    abstraction.display()
//    abstraction.demoCode() // error
}