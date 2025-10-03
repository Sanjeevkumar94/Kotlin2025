package com.example.mykotlinpractice.range

fun main(){
    var num = 20

  var result=  when(num){
        11-> "Eleven"
        12->"Twelve"
        in 13 until 20->"Number in Range"
        else->"Not in range"
    }

    println(result)

}