package com.example.mykotlinpractice.extension

fun main(){

println("Aman Preet".removeSpaces())
 println(User("Sanjeev").sayHi())

}


fun User.sayHi() = "hi ${this.name}"

fun String.removeSpaces():String{
    return this.replace(" ","")
}

class User(val name: String)
