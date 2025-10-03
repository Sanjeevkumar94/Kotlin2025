package com.example.mykotlinpractice.arraydemo




fun main(){

    val intArr = intArrayOf(1,2,3)
    val doubleArray = doubleArrayOf(1.1,2.3,4.4)

    intArr.forEachIndexed { index, i ->
        println("$index - $i ")
    }




}