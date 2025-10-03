package com.example.mykotlinpractice.EnumEx




enum class Day(val isWeekend:Boolean){
    Sunday(true),
    Monday(false);

fun todayIsWeekend(){

    if(isWeekend){
        println("$name is weekend")
    } else{
        println("$name is not weekend")

    }
}

}


fun main() {
    val day = Day.Sunday
    day.todayIsWeekend()
}


