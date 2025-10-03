package com.example.mykotlinpractice.generic

class Generic<T>(var number:T){
    fun setValue(value:T) {
        number = value
    }
    fun getValue() = number
}

fun main(){
    val obj = Generic<Int>(10)
    println(obj.getValue())

}


