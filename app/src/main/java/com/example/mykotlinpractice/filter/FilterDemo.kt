package com.example.mykotlinpractice.filter

fun main(){

    val num = listOf(1,2,3,4)
    val list = num.filter{  it%2!=0}
    println(list)
}

