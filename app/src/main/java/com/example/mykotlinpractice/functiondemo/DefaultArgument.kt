package com.example.mykotlinpractice.functiondemo


fun main(){
printMessage()
}

fun printMessage(count:Int=2){    // count variable is val type you can't assign value again
    for (i in 1..count){
        println("Hello $i")
    }
}
