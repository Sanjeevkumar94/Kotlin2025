package com.example.mykotlinpractice.listmap

class ListMapEx {
}


fun main() {
    var listImmutable  = listOf(1, 2, 3)

    println(listImmutable.indexOf(1))
    println(listImmutable.contains(1))


    var listMutable = mutableListOf(1,2,3)
    listMutable.add(4)


    listMutable.forEach {
        println(it)
    }

   var evenNumbers = listMutable.filter { it%2==0 }

    println(evenNumbers)

    var squareNumbers = listMutable.map { it*2 }
    println(squareNumbers)

}