package com.example.mykotlinpractice.filter



fun main(){
    val list = listOf(1,2,3)
    println(list.map { it*2 })

    list.forEach {
        println(it)
    }

    list.forEachIndexed { index, value ->
        println("Index: $index, Value: $value")
    }
}

