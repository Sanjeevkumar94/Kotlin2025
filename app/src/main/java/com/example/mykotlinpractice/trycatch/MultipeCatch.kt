package com.example.mykotlinpractice.trycatch

fun main() {

    try {
        val arr = arrayOf(1, 2, 3)
        println(arr[5])

    } catch (e: Exception) {
        when(e){
            is ArrayIndexOutOfBoundsException ->  println("Index error: ${e.message}")
            is NullPointerException->  println("Null  error: ${e.message}")
            else-> println("Unknown error: ${e.message}")
        }
    }

}




