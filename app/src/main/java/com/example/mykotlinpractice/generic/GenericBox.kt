package com.example.mykotlinpractice.generic

class GenericBox<Y>( var values:Y) {
    fun getValue() = values
    fun setValue(type:Y) {
        values = type
    }
}



fun main(){
    println(GenericBox<Int>(12).getValue())
    println(GenericBox<String>("Hiii").getValue())
}