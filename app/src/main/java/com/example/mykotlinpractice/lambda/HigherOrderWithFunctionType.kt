package com.example.mykotlinpractice.lambda

fun main(){
    calculation(10,20,::addNumber)
}

fun addNumber(a:Int,b:Int):Int{
    return a+b
}


fun calculation(a:Int,b:Int,fn:(Int,Int)->Int){
    val result =fn(a,b)
    println(result)
}