package com.example.mykotlinpractice.constructoe

fun main(){

    val car1 = Exam1("Swift",4,"5")
    car1.showCarInfo()
}

class Exam2(  name:String,  tyres :Int, maxSeating:String) {
    init {
        println("car name is $name")
    }

}