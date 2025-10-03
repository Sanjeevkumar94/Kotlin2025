package com.example.mykotlinpractice.overriding




open class A{
  open  fun display(){
        println("I am A Display")
    }

    fun showA(){
        println("Show A")
    }
}

class B:A(){
    override fun display(){
      println("I am B Display")
    }

    fun showB(){
        println("Show B")
    }
}

fun main(){
    var aObjectRefernec:A = B()
    aObjectRefernec.display()
    aObjectRefernec.showA()
//    aObjectRefernec.showB()

}