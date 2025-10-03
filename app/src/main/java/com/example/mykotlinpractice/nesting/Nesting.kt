package com.example.mykotlinpractice.nesting

class Nesting {
    var i = 0

    inner class NestedClass{
        fun show(){
            println("Hello $i")
        }
    }

}

fun main(){

    val obj = Nesting().NestedClass()
    obj.show()
}