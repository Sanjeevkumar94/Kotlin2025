package com.example.mykotlinpractice.trycatch

import android.text.TextUtils

class CustomExceptions(message:String):Exception(message)

fun check(name:String?){

    if (name.isNullOrBlank()) {
        throw CustomExceptions("Not valid name")
    } else{
        println("Your name is $name")
    }

}
fun main()
{
try {
    check(null)

} catch (e:Exception){
    println(e.message)
}
}
