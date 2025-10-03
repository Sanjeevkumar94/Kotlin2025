package com.example.mykotlinpractice.functiondemo



fun main(){
    var fu: (name: String) -> Unit = ::printName
    fu("Ram")
}

fun printName(name:String){
    println("Name is $name")
}