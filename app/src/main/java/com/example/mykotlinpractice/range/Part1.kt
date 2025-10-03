package com.example.mykotlinpractice.range

fun main(){

    var num =5
    var result = num in 1..5
    println(result)    // true


    var result2 = num in   1 until 5
    println(result2)   // false



    (1..10).forEach{
        println(it)
    }


}