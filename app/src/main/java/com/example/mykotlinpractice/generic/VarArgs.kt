package com.example.mykotlinpractice.generic



fun <T>add(vararg value:T){

    for (item in value){
        println(item)
    }
}

fun main(){

add(1,2,3)
    add("Hi",12)
}