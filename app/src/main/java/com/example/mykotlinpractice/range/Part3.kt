package com.example.mykotlinpractice.range

fun main(){

    //Using Ranges in Loops
    for ( i in 1..5){
        println(i)
    }


    //Checking if a Value is in a Range
    val num = 5
    if (num in 1..10) {
        println("In range")
    }


   // Character and String Ranges
    val charRange = 'a'..'z'
    println('m' in charRange) // true

}