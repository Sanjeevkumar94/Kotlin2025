package com.example.mykotlinpractice.whiledo


fun main(){

    var tableNo=2

    for (num in 1..10){
        println("$tableNo * $num = ${tableNo*num}")
    }


    for(num in 0 until 10){
        println(num)
    }


}