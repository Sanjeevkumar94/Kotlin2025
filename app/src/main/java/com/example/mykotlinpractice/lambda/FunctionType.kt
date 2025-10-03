package com.example.mykotlinpractice.lambda




fun main(){
    var addFunction:(Double,Double)->Double = ::add
    println(addFunction(10.0,20.0))
    var  subtractFunction:(a:Double,b:Double)->Double = ::subtract
    println(subtractFunction(20.0,10.0))

}



fun add(a:Double,b:Double):Double = a+b
fun subtract(a:Double,b:Double):Double = a-b
