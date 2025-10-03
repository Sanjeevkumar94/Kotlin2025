package com.example.mykotlinpractice.ifelse

fun main() {
    var a =10
    var b=10
    var isAdd=true

    var result = if(isAdd){
       var c = a+b
        "Result is add $c"
    } else{
       var c = a-b
        c
    }
    println(result)
}