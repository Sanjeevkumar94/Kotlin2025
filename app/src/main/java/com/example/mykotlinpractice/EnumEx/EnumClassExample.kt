package com.example.mykotlinpractice.EnumEx

fun main(){
    val day = Days.Sunday

    println(day.greatDay())
}

enum class Days{
    Sunday,
    Monday,
    Tuesday,
    Wednesday,
    Thursday,
    Friday,
    Saturday;


    fun greatDay() = "$this nice day"
}



