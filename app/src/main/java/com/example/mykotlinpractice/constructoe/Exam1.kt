package com.example.mykotlinpractice.constructoe


fun main(){

    val car1 = Exam1("Swift",4,"5")

    car1.showCarInfo()
}

class Exam1( name:String,  tyres :Int, maxSeating:String) {

    val name2 = name
    fun showCarInfo(){
        println("Car name is $name2")
    }


}