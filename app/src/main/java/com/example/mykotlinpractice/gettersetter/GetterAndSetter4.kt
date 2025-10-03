package com.example.mykotlinpractice.gettersetter

class GetterAndSetter4 {

    var myAge:Int=0

    var getImage:Int=0
        get() {
            myAge += 18
            return myAge
        }

}



fun main(){

    var objct = GetterAndSetter4()

    objct.getImage

    println("My age ${objct.myAge}")
    println("My age ${objct.getImage}")

}