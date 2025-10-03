package com.example.mykotlinpractice.interfaceEx

class InterfaceClass:MyInterFace {
    override fun display() {
        println("Display value")
    }
    fun myClassFunction(){
        println("MyClass Function")
    }


    override fun show(){
        println("Showing class Value")

    }
}



interface MyInterFace{
    fun display()
    fun show(){
        println("Showing Value")

    }
}


fun main(){
    val myClass:MyInterFace = InterfaceClass()
    myClass.display()
    myClass.show()
//    myClass.myClassFunction()
}