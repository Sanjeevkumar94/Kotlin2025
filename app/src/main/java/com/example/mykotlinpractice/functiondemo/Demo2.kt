package com.example.mykotlinpractice.functiondemo


fun main(){
    println( "Number is ${evenOrOdd(11)}")
}

fun evenOrOdd(num:Int):String{
    return if(num%2==0) "even" else "Odd"
}